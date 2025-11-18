package com.example.tictactoe;

public class TicTacToeModel {
    public static final int EMPTY = 0;
    public static final int PLAYER_X = 1;
    public static final int PLAYER_O = 2;

    private int[][] board;
    private int currentPlayer;
    private boolean gameActive;

    public TicTacToeModel() {
        board = new int[3][3];
        resetGame();
    }



    public int[][] getBoard() {
        return board;
    }

    public void resetCell(int row, int col) {
        board[row][col] = EMPTY;
        gameActive = true; // keep game active after undo
    }


    public void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = EMPTY;
            }
        }
        currentPlayer = PLAYER_X;
        gameActive = true;
    }


    public boolean isLegal(int row, int col) {
        return gameActive && board[row][col] == EMPTY;
    }


    public boolean makeMove(int row, int col) {
        if (!isLegal(row, col)) {
            return false;
        }
        board[row][col] = currentPlayer;
        return true;
    }


    public void changePlayer() {
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }


    public int checkWin() {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] != EMPTY && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                gameActive = false;
                return board[i][0];
            }
        }

        for (int j = 0; j < 3; j++) {
            if (board[0][j] != EMPTY && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                gameActive = false;
                return board[0][j];
            }
        }

        if (board[0][0] != EMPTY && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            gameActive = false;
            return board[0][0];
        }

        if (board[0][2] != EMPTY && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            gameActive = false;
            return board[0][2];
        }

        return EMPTY;
    }


    public boolean isTie() {
        if (checkWin() != EMPTY) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }

        gameActive = false;
        return true;
    }
}

