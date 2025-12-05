package tictactoe;

public class Board {
    private final char[][] cells = new char[3][3];
    private char winner = '\0';
    private boolean draw = false;

    public Board() {
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c] = ' ';
            }
        }
        winner = '\0';
        draw = false;
    }

    public boolean placeMark(int row, int col, char mark) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) return false;
        if (cells[row][col] != ' ') return false;
        cells[row][col] = mark;
        updateGameState(mark);
        return true;
    }

    private void updateGameState(char mark) {
        // Check rows, columns, diagonals
        for (int i = 0; i < 3; i++) {
            // row
            if (cells[i][0] == mark && cells[i][1] == mark && cells[i][2] == mark) {
                winner = mark;
                return;
            }
            // column
            if (cells[0][i] == mark && cells[1][i] == mark && cells[2][i] == mark) {
                winner = mark;
                return;
            }
        }
        // main diagonal
        if (cells[0][0] == mark && cells[1][1] == mark && cells[2][2] == mark) {
            winner = mark;
            return;
        }
        // anti-diagonal
        if (cells[0][2] == mark && cells[1][1] == mark && cells[2][0] == mark) {
            winner = mark;
            return;
        }

        // Check draw
        if (isFull() && winner == '\0') {
            draw = true;
        }
    }

    public boolean isFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c] == ' ') return false;
            }
        }
        return true;
    }

    public char getCell(int row, int col) {
        return cells[row][col];
    }

    public char getWinner() {
        return winner;
    }

    public boolean isDraw() {
        return draw && winner == '\0';
    }

    public boolean isGameOver() {
        return winner != '\0' || draw;
    }
}

