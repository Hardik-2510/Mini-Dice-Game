package com.hackyboy.minidicegame;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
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
import java.util.List;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    private int numPlayers;
    private int currentPlayer = 1;
    private TextView turnText;
    private ImageView diceImage;
    private Button rollButton;

    // Game state tracking
    private List<boolean[]> playerProgress = new ArrayList<>(); 
    private List<LinearLayout> playerLayouts = new ArrayList<>();
    
    private List<List<ImageView>> playerPawns = new ArrayList<>();

    // Pawns drawables for each player's filled dots.
    private int[] pawnDrawables = {
        R.drawable.pawn_player1, 
        R.drawable.pawn_player2, 
        R.drawable.pawn_player3, 
        R.drawable.pawn_player4
    };
    private final int EMPTY_PAWN_DRAWABLE = R.drawable.pawn_empty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        numPlayers = getIntent().getIntExtra("NUM_PLAYERS", 2);
        turnText = findViewById(R.id.turnText);
        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);

        LinearLayout playerTop = findViewById(R.id.playerTop);
        LinearLayout playerRight = findViewById(R.id.playerRight);
        LinearLayout playerBottom = findViewById(R.id.playerBottom);
        LinearLayout playerLeft = findViewById(R.id.playerLeft);

        playerTop.setVisibility(View.GONE);
        playerRight.setVisibility(View.GONE);
        playerBottom.setVisibility(View.GONE);
        playerLeft.setVisibility(View.GONE);

        if (numPlayers == 2) {
            playerLayouts.add(playerTop);
            playerLayouts.add(playerBottom);
        } else if (numPlayers == 3) {
            playerLayouts.add(playerTop);
            playerLayouts.add(playerLeft);
            playerLayouts.add(playerRight);
        } else if (numPlayers == 4) {
            playerLayouts.add(playerTop);
            playerLayouts.add(playerRight);
            playerLayouts.add(playerBottom);
            playerLayouts.add(playerLeft);
        }

        for (int i = 0; i < numPlayers; i++) {
            playerProgress.add(new boolean[6]); 
            playerPawns.add(new ArrayList<>());
            buildPlayerBoard(playerLayouts.get(i), i);
            playerLayouts.get(i).setVisibility(View.VISIBLE);
        }

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });

        updateTurnText();
    }
    
    private void buildPlayerBoard(LinearLayout playerLayout, int playerIndex) {
        playerLayout.setOrientation(LinearLayout.VERTICAL);
        
        for (int row = 0; row < 2; row++) {
            LinearLayout rowLayout = new LinearLayout(this);
            rowLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);

            for (int col = 0; col < 3; col++) {
                ImageView pawn = new ImageView(this);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    (int) getResources().getDimension(R.dimen.pawn_size),
                    (int) getResources().getDimension(R.dimen.pawn_size));
                params.setMargins(8, 8, 8, 8);
                pawn.setLayoutParams(params);
                
                pawn.setImageResource(EMPTY_PAWN_DRAWABLE);
                
                playerPawns.get(playerIndex).add(pawn);
                rowLayout.addView(pawn);
            }
            playerLayout.addView(rowLayout);
        }
    }

    private void rollDice() {
        rollButton.setEnabled(false);

        // 1. Show the rolling frames animation
        diceImage.setImageResource(R.drawable.dice_roll);
        AnimationDrawable frameAnimation = (AnimationDrawable) diceImage.getDrawable();
        if (frameAnimation != null) {
            frameAnimation.start();
        }

        // 2. Start the tween animation (rotate, scale, translate)
        Animation rollAnim = AnimationUtils.loadAnimation(this, R.anim.roll);
        
        rollAnim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                if (frameAnimation != null) {
                    frameAnimation.stop();
                }

                // 3. Set the final dice face and handle game logic
                int rolledNumber = new Random().nextInt(6) + 1;
                int drawableResource = getResources().getIdentifier("dice" + rolledNumber, "drawable", getPackageName());
                diceImage.setImageResource(drawableResource);

                handleGameLogic(rolledNumber);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });

        diceImage.startAnimation(rollAnim);
    }

    private void handleGameLogic(int rolledNumber) {
        int playerIndex = currentPlayer - 1;
        int dotIndex = rolledNumber - 1;

        boolean[] progress = playerProgress.get(playerIndex);
        
        if (!progress[dotIndex]) {
            progress[dotIndex] = true;
            ImageView pawn = playerPawns.get(playerIndex).get(dotIndex);
            pawn.setImageResource(pawnDrawables[playerIndex]);

            if (checkWin(playerIndex)) {
                showWinDialog();
                return;
            }
        }

        currentPlayer++;
        if (currentPlayer > numPlayers) {
            currentPlayer = 1;
        }
        updateTurnText();
        rollButton.setEnabled(true);
    }
    
    private boolean checkWin(int playerIndex) {
        boolean[] progress = playerProgress.get(playerIndex);
        for (boolean filled : progress) {
            if (!filled) {
                return false;
            }
        }
        return true;
    }

    private void showWinDialog() {
        rollButton.setEnabled(false);

        new AlertDialog.Builder(this)
            .setTitle("WINNER!")
            .setMessage("Player " + currentPlayer + " wins the game!")
            .setPositiveButton("Back to Home Screen", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    Intent intent = new Intent(GameActivity.this, MainMenuActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish(); 
                }
            })
            .setCancelable(false)
            .show();
    }

    private void updateTurnText() {
        turnText.setText("Player " + currentPlayer + "'s Turn");
    }
}
