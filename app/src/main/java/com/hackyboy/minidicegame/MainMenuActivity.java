package com.hackyboy.minidicegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);
    }

    public void start2(View view) {
        selectGameType(2);
    }

    public void start3(View view) {
        selectGameType(3);
    }

    public void start4(View view) {
        selectGameType(4);
    }

    private void selectGameType(int players) {
        Intent intent = new Intent(this, GameSelectionActivity.class);
        intent.putExtra("NUM_PLAYERS", players);
        startActivity(intent);
    }

    // Removed startOddEvenGame, as player count buttons now lead to selection

    public void openHelp(View view) {
        startActivity(new Intent(this, HelpActivity.class));
    }

    public void exitApp(View view) {
        finish();
    }
}
