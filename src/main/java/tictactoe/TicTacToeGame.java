package tictactoe;

public class TicTacToeGame {
    private final Board board = new Board();
    private final PlayerStats playerX;
    private final PlayerStats playerO;
    private char currentMark = 'X';

    public TicTacToeGame(PlayerStats playerX, PlayerStats playerO) {
        this.playerX = playerX;
        this.playerO = playerO;
    }

    public Board getBoard() {
        return board;
    }

    public PlayerStats getPlayerX() {
        return playerX;
    }

    public PlayerStats getPlayerO() {
        return playerO;
    }

    public char getCurrentMark() {
        return currentMark;
    }

    public boolean makeMove(int row, int col) {
        if (board.isGameOver()) return false;
        boolean placed = board.placeMark(row, col, currentMark);
        if (placed && !board.isGameOver()) {
            currentMark = (currentMark == 'X') ? 'O' : 'X';
        }
        return placed;
    }

    public void reset() {
        board.reset();
        currentMark = 'X';
    }

    //Update stats after game
    public void updateStatsOnGameOver() {
        if (!board.isGameOver()) return;

        char w = board.getWinner();
        if (w == 'X') {
            playerX.incrementWins();
            playerO.incrementLosses();
        } else if (w == 'O') {
            playerO.incrementWins();
            playerX.incrementLosses();
        }
    }
}
