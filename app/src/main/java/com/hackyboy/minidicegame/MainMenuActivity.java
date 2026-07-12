package com.hackyboy.minidicegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

// AdMob Imports
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Arrays;
import java.util.List;

public class MainMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        // 1. Initialize the Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // 2. Force your specific phone to receive test ads
        List<String> testDeviceIds = Arrays.asList("C60D62C8BBFF14F1D62790338CDFD467");
        RequestConfiguration configuration =
                new RequestConfiguration.Builder().setTestDeviceIds(testDeviceIds).build();
        MobileAds.setRequestConfiguration(configuration);

        // 3. Find the AdView and load the ad
        AdView adView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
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

    public void openHelp(View view) {
        startActivity(new Intent(this, HelpActivity.class));
    }

    public void exitApp(View view) {
        finish();
    }
}