package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {

    private final TicTacToeGame game;
    private final StatsRepository statsRepository;

    private final JButton[][] buttons = new JButton[3][3];
    private final JLabel statusLabel = new JLabel();
    private final JLabel scoreLabel = new JLabel();

    public TicTacToeFrame(TicTacToeGame game, StatsRepository statsRepository) {
        super("Tic-Tac-Toe");
        this.game = game;
        this.statsRepository = statsRepository;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        Font buttonFont = new Font(Font.SANS_SERIF, Font.BOLD, 48);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                final int row = r;
                final int col = c;
                JButton btn = new JButton(" ");
                btn.setFont(buttonFont);
                btn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        handleMove(row, col);
                    }
                });
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(statusLabel);
        infoPanel.add(scoreLabel);

        add(boardPanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);

        createMenuBar();

        updateStatusLabel();
        updateScoreLabel();

        pack();
        // center on screen
        setLocationRelativeTo(null);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Game");

        JMenuItem newMatchItem = new JMenuItem("New Match (new players)");
        newMatchItem.addActionListener(e -> startNewMatch());

        JMenuItem resetItem = new JMenuItem("Reset Board (same players)");
        resetItem.addActionListener(e -> resetBoard());

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(newMatchItem);
        gameMenu.add(resetItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);
        menuBar.add(gameMenu);
        setJMenuBar(menuBar);
    }

    private void handleMove(int row, int col) {
        if (!game.makeMove(row, col)) {
            return;
        }
        buttons[row][col].setText(String.valueOf(game.getBoard().getCell(row, col)));
        updateStatusLabel();

        if (game.getBoard().isGameOver()) {
            game.updateStatsOnGameOver();
            statsRepository.save();
            updateScoreLabel();
            showGameOverDialog();
        }
    }

    private void showGameOverDialog() {
        Board board = game.getBoard();
        String message;
        if (board.getWinner() == 'X') {
            message = "Player X (" + game.getPlayerX().getNickname() + ") wins!";
        } else if (board.getWinner() == 'O') {
            message = "Player O (" + game.getPlayerO().getNickname() + ") wins!";
        } else {
            message = "It's a draw!";
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                message + "\nPlay again with the same players?",
                "Game Over",
                JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            startNewMatch();
        }
    }

    private void resetBoard() {
        game.reset();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setText(" ");
            }
        }
        updateStatusLabel();
    }

    private void startNewMatch() {
        String nameX = JOptionPane.showInputDialog(this, "Enter nickname for Player X:");
        if (nameX == null || nameX.trim().isEmpty()) {
            return;
        }
        String nameO = JOptionPane.showInputDialog(this, "Enter nickname for Player O:");
        if (nameO == null || nameO.trim().isEmpty()) {
            return;
        }

        PlayerStats newX = statsRepository.getOrCreate(nameX);
        PlayerStats newO = statsRepository.getOrCreate(nameO);

        TicTacToeGame newGame = new TicTacToeGame(newX, newO);
        
        this.game.reset();
        

        //new frame
        SwingUtilities.invokeLater(() -> {
            TicTacToeFrame newFrame = new TicTacToeFrame(newGame, statsRepository);
            newFrame.setVisible(true);
        });
        dispose();
    }

    private void updateStatusLabel() {
        if (game.getBoard().isGameOver()) {
            if (game.getBoard().getWinner() == 'X') {
                statusLabel.setText("Winner: X (" + game.getPlayerX().getNickname() + ")");
            } else if (game.getBoard().getWinner() == 'O') {
                statusLabel.setText("Winner: O (" + game.getPlayerO().getNickname() + ")");
            } else {
                statusLabel.setText("Draw!");
            }
        } else {
            String playerName = (game.getCurrentMark() == 'X')
                    ? game.getPlayerX().getNickname()
                    : game.getPlayerO().getNickname();
            statusLabel.setText("Turn: " + game.getCurrentMark() + " (" + playerName + ")");
        }
    }

    private void updateScoreLabel() {
        PlayerStats px = game.getPlayerX();
        PlayerStats po = game.getPlayerO();
        scoreLabel.setText(
                String.format("X: %s [W: %d, L: %d]    |    O: %s [W: %d, L: %d]",
                        px.getNickname(), px.getWins(), px.getLosses(),
                        po.getNickname(), po.getWins(), po.getLosses())
        );
    }
}
