package com.hackyboy.minidicegame;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class OriginalGameActivity extends AppCompatActivity {

    private ImageView diceImage;
    private Button rollButton;
    private TextView turnText;

    private int currentPlayer = 1;
    private final int numPlayers = 4; // Assuming 4 players

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_original_game);

        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);
        turnText = findViewById(R.id.turnText);

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });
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

                // 3. Set the final dice face
                int rolledNumber = new Random().nextInt(6) + 1;
                int drawableResource = getResources().getIdentifier("dice" + rolledNumber, "drawable", getPackageName());
                diceImage.setImageResource(drawableResource);
                
                currentPlayer = (currentPlayer % numPlayers) + 1;
                turnText.setText("Player " + currentPlayer + "'s Turn");
                rollButton.setEnabled(true);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });

        diceImage.startAnimation(rollAnim);
    }
}
