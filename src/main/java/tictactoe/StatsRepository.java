package tictactoe;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class StatsRepository {

    private final Path filePath;
    private final Map<String, PlayerStats> statsMap = new HashMap<>();

    public StatsRepository(String fileName) {
        this.filePath = Paths.get(fileName);
        load();
    }

    private String normalizeKey(String nickname) {
        return nickname.trim().toLowerCase();
    }

    public synchronized PlayerStats getOrCreate(String nickname) {
        String key = normalizeKey(nickname);
        PlayerStats stats = statsMap.get(key);
        if (stats == null) {
            stats = new PlayerStats(nickname.trim());
            statsMap.put(key, stats);
        }
        return stats;
    }

    public synchronized Collection<PlayerStats> getAllStats() {
        return Collections.unmodifiableCollection(statsMap.values());
    }

    private void load() {
        if (!Files.exists(filePath)) {
            return;
        }
        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty()) continue;
                PlayerStats stats = PlayerStats.fromCsv(line);
                statsMap.put(normalizeKey(stats.getNickname()), stats);
            }
        } catch (IOException e) {
            System.err.println("Failed load stats: " + e.getMessage());
        }
    }

    public synchronized void save() {
        List<String> lines = new ArrayList<>();
        for (PlayerStats stats : statsMap.values()) {
            lines.add(stats.toCsv());
        }
        try {
            Files.write(filePath, lines, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);
        } catch (IOException e) {
            System.err.println("Failed save stats: " + e.getMessage());
        }
    }
}

