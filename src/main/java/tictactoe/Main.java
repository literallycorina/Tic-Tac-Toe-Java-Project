package tictactoe;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StatsRepository repo = new StatsRepository("player_stats.txt");

            String nameX = JOptionPane.showInputDialog(null, "Enter name for Player X:");
            if (nameX == null || nameX.trim().isEmpty()) {
                System.exit(0);
            }

            String nameO = JOptionPane.showInputDialog(null, "Enter name for Player O:");
            if (nameO == null || nameO.trim().isEmpty()) {
                System.exit(0);
            }

            PlayerStats playerX = repo.getOrCreate(nameX);
            PlayerStats playerO = repo.getOrCreate(nameO);

            TicTacToeGame game = new TicTacToeGame(playerX, playerO);
            TicTacToeFrame frame = new TicTacToeFrame(game, repo);
            frame.setVisible(true);
        });
    }
}
