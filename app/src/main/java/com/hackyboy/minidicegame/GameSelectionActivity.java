package com.hackyboy.minidicegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameSelectionActivity extends AppCompatActivity {

    private int numPlayers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_selection);

        numPlayers = getIntent().getIntExtra("NUM_PLAYERS", 2);

        TextView title = findViewById(R.id.selectionTitle);
        title.setText("Start Game with " + numPlayers + " Players");
    }

    public void startOriginalGame(View view) {
        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("NUM_PLAYERS", numPlayers);
        startActivity(intent);
    }

    public void startOddEvenGame(View view) {
        Intent intent = new Intent(this, OddEvenActivity.class);
        intent.putExtra("NUM_PLAYERS", numPlayers);
        startActivity(intent);
    }
}
