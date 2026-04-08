package com.hackyboy.minidicegame;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImage;
    private Button rollButton;
    private TextView turnText;
    private LinearLayout playerBoardsLayout;

    private ArrayList<Player> players = new ArrayList<>();
    private int currentPlayerIndex = 0;
    private DiceRoller diceRoller;

    private int[] playerColors = {
            R.drawable.pawn_player1,
            R.drawable.pawn_player2,
            R.drawable.pawn_player3,
            R.drawable.pawn_player4
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);
        turnText = findViewById(R.id.turnText);
        playerBoardsLayout = findViewById(R.id.playerBoardsLayout);

        diceRoller = new DiceRoller();

        // Choose number of players
        String[] playerOptions = {"2 Players", "3 Players", "4 Players"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Number of Players");
        builder.setCancelable(false);
        builder.setItems(playerOptions, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                int numPlayers = which + 2;
                players.clear();
                for (int i = 1; i <= numPlayers; i++) {
                    players.add(new Player("Player " + i));
                }
                setupPlayerBoards();
                updateTurnText();
            }
        });
        builder.show();

        rollButton.setOnClickListener(v -> {

            rollButton.setEnabled(false);

            // Set the animation-list as background or image resource
            diceImage.setImageResource(R.drawable.dice_roll);
            AnimationDrawable frameAnimation = (AnimationDrawable) diceImage.getDrawable();
            frameAnimation.start();

            Animation rollAnim = AnimationUtils.loadAnimation(
                    MainActivity.this, R.anim.roll);
            diceImage.startAnimation(rollAnim);

            rollAnim.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {}

                @Override
                public void onAnimationEnd(Animation animation) {
                    frameAnimation.stop();
                    int diceValue = diceRoller.roll();
                    updateDiceImage(diceValue);

                    Player currentPlayer = players.get(currentPlayerIndex);
                    boolean filled = currentPlayer.fillDot(diceValue - 1);

                    if (filled) {
                        fillDotInUI(currentPlayerIndex, diceValue - 1);
                    }

                    if (currentPlayer.hasWon()) {
                        turnText.setText(currentPlayer.getName() + " WINS!");
                        rollButton.setEnabled(false);
                    } else {
                        currentPlayerIndex =
                                (currentPlayerIndex + 1) % players.size();
                        updateTurnText();
                        rollButton.setEnabled(true);
                    }
                }

                @Override
                public void onAnimationRepeat(Animation animation) {}
            });
        });

    }

    private void updateDiceImage(int value) {
        switch (value) {
            case 1: diceImage.setImageResource(R.drawable.dice1); break;
            case 2: diceImage.setImageResource(R.drawable.dice2); break;
            case 3: diceImage.setImageResource(R.drawable.dice3); break;
            case 4: diceImage.setImageResource(R.drawable.dice4); break;
            case 5: diceImage.setImageResource(R.drawable.dice5); break;
            case 6: diceImage.setImageResource(R.drawable.dice6); break;
        }
    }

    private void setupPlayerBoards() {
        playerBoardsLayout.removeAllViews();
        for (int pIndex = 0; pIndex < players.size(); pIndex++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(10,10,10,10);

            for (int i = 0; i < 6; i++) {
                ImageView pawn = new ImageView(this);
                pawn.setImageResource(R.drawable.pawn_empty);
                pawn.setId(View.generateViewId());
                row.addView(pawn);
            }

            playerBoardsLayout.addView(row);
        }
    }

    private void fillDotInUI(int playerIndex, int dotIndex) {
        LinearLayout row = (LinearLayout) playerBoardsLayout.getChildAt(playerIndex);
        ImageView pawn = (ImageView) row.getChildAt(dotIndex);
        pawn.setImageResource(playerColors[playerIndex]);
    }

    private void updateTurnText() {
        Player current = players.get(currentPlayerIndex);
        turnText.setText(current.getName() + "'s turn");
    }
}
