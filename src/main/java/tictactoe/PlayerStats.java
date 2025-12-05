package tictactoe;

public class PlayerStats {
    private final String nickname;
    private int wins;
    private int losses;

    public PlayerStats(String nickname) {
        this(nickname, 0, 0);
    }

    public PlayerStats(String nickname, int wins, int losses) {
        this.nickname = nickname;
        this.wins = wins;
        this.losses = losses;
    }

    public String getNickname() {
        return nickname;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementWins() {
        wins++;
    }

    public void incrementLosses() {
        losses++;
    }

    public String toCsv() {
        // nickname,wins,losses
        return nickname.replace(",", "_") + "," + wins + "," + losses;
    }

    public static PlayerStats fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid stats: " + line);
        }
        String nickname = parts[0];
        int wins = Integer.parseInt(parts[1]);
        int losses = Integer.parseInt(parts[2]);
        return new PlayerStats(nickname, wins, losses);
    }
}

