package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
//
public class MainActivity extends AppCompatActivity {
    private TicTacToeModel model;
    private Button[][] buttons;

    
    private int playerXWins = 0;
    private int playerOWins = 0;
    private int ties = 0;

    private TextView playerXScoreTextView;
    private TextView playerOScoreTextView;
    private TextView tieScoreTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        model = new TicTacToeModel();


        playerXScoreTextView = findViewById(R.id.player_x_score);
        playerOScoreTextView = findViewById(R.id.player_o_score);
        tieScoreTextView = findViewById(R.id.tie_score); // MUST exist in layout


        buttons = new Button[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String buttonID = "btn" + i + j;
                int resID = getResources().getIdentifier(buttonID, "id", getPackageName());
                buttons[i][j] = findViewById(resID);
            }
        }


        updateScoreboard();
    }

    private void makeComputerMove() {
        int[][] board = model.getBoard();
        int row = -1, col = -1;


        for (int i = 0; i < 3; i++) {
            int countX = 0, countEmpty = 0, emptyCol = -1;
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == TicTacToeModel.PLAYER_X) countX++;
                if (board[i][j] == TicTacToeModel.EMPTY) { countEmpty++; emptyCol = j; }
            }
            if (countX == 2 && countEmpty == 1) { row = i; col = emptyCol; break; }
        }


        if (row == -1) {
            for (int j = 0; j < 3; j++) {
                int countX = 0, countEmpty = 0, emptyRow = -1;
                for (int i = 0; i < 3; i++) {
                    if (board[i][j] == TicTacToeModel.PLAYER_X) countX++;
                    if (board[i][j] == TicTacToeModel.EMPTY) { countEmpty++; emptyRow = i; }
                }
                if (countX == 2 && countEmpty == 1) { row = emptyRow; col = j; break; }
            }
        }


        if (row == -1) {
            int countX = 0, countEmpty = 0, emptyIndex = -1;
            for (int i = 0; i < 3; i++) {
                if (board[i][i] == TicTacToeModel.PLAYER_X) countX++;
                if (board[i][i] == TicTacToeModel.EMPTY) { countEmpty++; emptyIndex = i; }
            }
            if (countX == 2 && countEmpty == 1) { row = emptyIndex; col = emptyIndex; }
        }


        if (row == -1) {
            int countX = 0, countEmpty = 0, emptyIndex = -1;
            for (int i = 0; i < 3; i++) {
                if (board[i][2 - i] == TicTacToeModel.PLAYER_X) countX++;
                if (board[i][2 - i] == TicTacToeModel.EMPTY) { countEmpty++; emptyIndex = i; }
            }
            if (countX == 2 && countEmpty == 1) { row = emptyIndex; col = 2 - emptyIndex; }
        }

        if (row == -1) {
            do {
                row = (int) (Math.random() * 3);
                col = (int) (Math.random() * 3);
            } while (!model.isLegal(row, col));
        }

        model.makeMove(row, col);
        Button btn = buttons[row][col];
        btn.setText("O");
        btn.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_light));
        btn.setEnabled(false);

        // Check win/tie
        int winner = model.checkWin();
        if (winner != TicTacToeModel.EMPTY) {
            String winnerText = "Player O Wins!";
            playerOWins++;
            Toast.makeText(this, winnerText, Toast.LENGTH_LONG).show();
            updateScoreboard();
            disableBoard();
        } else if (model.isTie()) {
            Toast.makeText(this, "It's a Tie!", Toast.LENGTH_LONG).show();
            ties++;
            updateScoreboard();
            disableBoard();
        } else {
            model.changePlayer();
        }
    }

    public void onCellClick(View view) {
        String tag = (String) view.getTag();
        int row = Character.getNumericValue(tag.charAt(0));
        int col = Character.getNumericValue(tag.charAt(1));

        if (model.isLegal(row, col)) {
            Button btn = (Button) view;

            if (model.getCurrentPlayer() == TicTacToeModel.PLAYER_X) {
                btn.setText("X");
                btn.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_light));
            } else {
                btn.setText("O");
                btn.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_light));
            }

            model.makeMove(row, col);

            int winner = model.checkWin();
            if (winner != TicTacToeModel.EMPTY) {
                String winnerText;
                if (winner == TicTacToeModel.PLAYER_X) {
                    winnerText = "Player X Wins!";
                    playerXWins++;
                } else {
                    winnerText = "Player O Wins!";
                    playerOWins++;
                }
                Toast.makeText(this, winnerText, Toast.LENGTH_LONG).show();
                updateScoreboard();
                disableBoard();
            } else if (model.isTie()) {
                Toast.makeText(this, "It's a Tie!", Toast.LENGTH_LONG).show();
                ties++;
                updateScoreboard();
                disableBoard();
            } else {
                model.changePlayer();
                if (model.getCurrentPlayer() == TicTacToeModel.PLAYER_O) {
                    makeComputerMove();
                }
            }
        } else {
            Toast.makeText(this, "Illegal Move", Toast.LENGTH_SHORT).show();
        }
    }

    public void resetGame(View view) {
        model.resetGame();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
                buttons[i][j].setBackgroundResource(R.drawable.tic_tac_toe_cell);
            }
        }
    }

    private void disableBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }

    private void updateScoreboard() {
        if (playerXScoreTextView != null) {
            playerXScoreTextView.setText(getString(R.string.player_x_score_label, playerXWins));
        }
        if (playerOScoreTextView != null) {
            playerOScoreTextView.setText(getString(R.string.player_o_score_label, playerOWins));
        }
        if (tieScoreTextView != null) {
            tieScoreTextView.setText(getString(R.string.tie_score_label, ties));
        }
    }
}