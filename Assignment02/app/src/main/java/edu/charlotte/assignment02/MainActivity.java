package edu.charlotte.assignment02;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements Button.OnClickListener {
    private final int[] tiles = {R.id.tile0, R.id.tile1, R.id.tile2, R.id.tile3, R.id.tile4, R.id.tile5, R.id.tile6, R.id.tile7, R.id.tile8 };
    private int[][] board = new int[3][3];
    private int playerTurn = 1;
    private int turnCount = 0;

    private int winner = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        newGame();
    }

    private int checkWin() {
        if (board[0][0] != 0 && board[0][0] == board[0][1] && board[0][0] == board[0][2]) return board[0][0];
        else if (board[1][0] != 0 && board[1][0] == board[1][1] && board[1][0] == board[1][2]) return board[1][0];
        else if (board[2][0] != 0 && board[2][0] == board[2][1] && board[2][0] == board[2][2]) return board[2][0];
        else if (board[0][0] != 0 && board[0][0] == board[1][0] && board[1][0] == board[2][0]) return board[0][0];
        else if (board[0][1] != 0 && board[0][1] == board[1][1] && board[1][1] == board[2][1]) return board[0][1];
        else if (board[0][2] != 0 && board[0][2] == board[1][2] && board[1][2] == board[2][2]) return board[0][2];
        else if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) return board[0][0];
        else if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) return board[0][2];
        return 0;
    }
    private void newGame() {
        playerTurn = 1;
        winner = 0;
        TextView tv = findViewById(R.id.playerIndicate);
        tv.setText("Current Turn: Player " + playerTurn);
        TextView winnerId = findViewById(R.id.winnerIndicator);
        winnerId.setText("Game ongoing...");
        turnCount = 0;
        board = new int[3][3];
        int tileCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int tileId = tiles[tileCount];
                Button button = findViewById(tileId);
                TileInfo tileInfo = new TileInfo(tileId, i, j);
                button.setTag(tileInfo);
                button.setText("");
                tileCount++;
            }
        }
    }

    public void onResetClick(View v) {
        newGame();
        Toast toast = Toast.makeText(this, "Game has been reset!", Toast.LENGTH_SHORT);
        toast.show();
    }
    @Override
    public void onClick(View v) {
        Button button = (Button) v;
        TileInfo tileInfo = (TileInfo) button.getTag();
        if (winner == 0 && !tileInfo.isMarked()) {
            turnCount++;
            tileInfo.setMarked(true);
            board[tileInfo.getX()][tileInfo.getY()] = playerTurn;
            if (playerTurn == 1) {
                tileInfo.setParity("X");
                button.setText("X");
            }
            else {
                tileInfo.setParity("O");
                button.setText("O");
            }
            // check for win or tie
            TextView winnerId = findViewById(R.id.winnerIndicator);
            winner = checkWin();
            if (winner != 0) {
                String winText = "Player " + winner + " wins!";
                winnerId.setText(winText);
                Toast toast = Toast.makeText(this, winText, Toast.LENGTH_SHORT);
                toast.show();
            }
            else if (turnCount >= 9) {
                String tieText = "It's a tie!";
                winnerId.setText(tieText);
                Toast toast = Toast.makeText(this, tieText, Toast.LENGTH_SHORT);
                toast.show();
            }
            // switch players
            if (playerTurn == 1) playerTurn = 2;
            else playerTurn = 1;
            TextView tv = findViewById(R.id.playerIndicate);
            tv.setText("Current Turn: Player " + playerTurn);
        }
    }
}