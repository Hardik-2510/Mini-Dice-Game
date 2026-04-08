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

public class OddEvenActivity extends AppCompatActivity {

    private int numPlayers;
    private int currentPlayer = 1;
    private TextView turnText;
    private ImageView diceImage;
    private Button rollButton;

    // Game state tracking
    private List<boolean[]> playerProgress = new ArrayList<>();
    private List<LinearLayout> playerLayouts = new ArrayList<>();
    private List<List<ImageView>> playerPawns = new ArrayList<>();

    // Stores the player's one-time choice: true for Even, false for Odd
    private List<Boolean> playerChoices = new ArrayList<>();
    
    // UI to display choice
    private List<TextView> playerChoiceTexts = new ArrayList<>();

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
        setContentView(R.layout.activity_odd_even);

        numPlayers = getIntent().getIntExtra("NUM_PLAYERS", 2);

        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);
        turnText = findViewById(R.id.turnText);
        
        playerChoiceTexts.add((TextView) findViewById(R.id.player1ChoiceText));
        playerChoiceTexts.add((TextView) findViewById(R.id.player2ChoiceText));
        playerChoiceTexts.add((TextView) findViewById(R.id.player3ChoiceText));
        playerChoiceTexts.add((TextView) findViewById(R.id.player4ChoiceText));

        LinearLayout playerTop = findViewById(R.id.playerTop);
        LinearLayout playerBottom = findViewById(R.id.playerBottom);
        LinearLayout playerLeft = findViewById(R.id.playerLeft);
        LinearLayout playerRight = findViewById(R.id.playerRight);

        playerLayouts.add(playerTop);
        playerLayouts.add(playerBottom);
        playerLayouts.add(playerLeft);
        playerLayouts.add(playerRight);

        for (int i = 0; i < numPlayers; i++) {
            playerProgress.add(new boolean[6]); 
            playerPawns.add(new ArrayList<>());
            playerChoices.add(null);
            buildPlayerBoard(playerLayouts.get(i), i);
        }

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });
        
        // Start the initial choice setup
        setupPlayerChoice(0);
        updateTurnText();
    }
    
    private void setupPlayerChoice(int playerIndex) {
        if (playerChoices.get(playerIndex) != null) return; 

        final String[] choices = {"Odd (1, 3, 5)", "Even (2, 4, 6)"};
        new AlertDialog.Builder(this)
            .setTitle("Player " + (playerIndex + 1) + ": Choose Odd or Even (One Time)")
            .setItems(choices, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    boolean isEvenChoice = (which == 1);
                    playerChoices.set(playerIndex, isEvenChoice);

                    updatePawnVisibility(playerIndex);
                    
                    String choiceString = isEvenChoice ? "Even" : "Odd";
                    playerChoiceTexts.get(playerIndex).setText("Player " + (playerIndex + 1) + ": " + choiceString);
                    
                    if (playerIndex < numPlayers - 1) {
                        setupPlayerChoice(playerIndex + 1);
                    } else {
                        rollButton.setEnabled(true);
                    }
                }
            })
            .setCancelable(false)
            .show();
            
        rollButton.setEnabled(false); 
    }

    private void updatePawnVisibility(int playerIndex) {
        Boolean isEvenChoice = playerChoices.get(playerIndex);
        if (isEvenChoice == null) return;

        List<ImageView> pawns = playerPawns.get(playerIndex);
        for (int i = 0; i < pawns.size(); i++) {
            ImageView pawn = pawns.get(i);
            boolean isDotEven = ((i + 1) % 2 == 0); 

            if (isEvenChoice == isDotEven) {
                pawn.setVisibility(View.VISIBLE);
            } else {
                pawn.setVisibility(View.INVISIBLE);
            }
        }
    }

    private void buildPlayerBoard(LinearLayout playerLayout, int playerIndex) {
        playerLayout.setOrientation(LinearLayout.VERTICAL);
        playerLayout.setVisibility(View.VISIBLE);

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

        boolean isRollEven = (rolledNumber % 2 == 0);
        boolean isPlayerChoiceEven = playerChoices.get(playerIndex);

        if (isRollEven == isPlayerChoiceEven) {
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
        }

        currentPlayer++;
        if (currentPlayer > numPlayers) {
            currentPlayer = 1;
        }
        updateTurnText();
        rollButton.setEnabled(true);
    }

    private boolean checkWin(int playerIndex) {
        boolean isEvenChoice = playerChoices.get(playerIndex);
        boolean[] progress = playerProgress.get(playerIndex);
        int filledCount = 0;
        
        for (int i = 0; i < 6; i++) {
            boolean isNumberEven = ((i + 1) % 2 == 0);
            if (isNumberEven == isEvenChoice) {
                if (progress[i]) {
                    filledCount++;
                }
            }
        }
        
        return filledCount == 3;
    }

    private void showWinDialog() {
        rollButton.setEnabled(false);

        new AlertDialog.Builder(this)
            .setTitle("WINNER!")
            .setMessage("Player " + currentPlayer + " wins the game!")
            .setPositiveButton("Back to Home Screen", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    Intent intent = new Intent(OddEvenActivity.this, MainMenuActivity.class);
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
