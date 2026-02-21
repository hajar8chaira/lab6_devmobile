package com.example.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle bundleState) {
        super.onCreate(bundleState);
        setContentView(R.layout.splash_activity);

        Thread splashThread = new Thread(() -> {
            try {
                Thread.sleep(6000);
            } catch (InterruptedException exception) {}

            startActivity(new Intent(SplashActivity.this, ListPizzaActivity.class));
            finish();
        });

        splashThread.start();
    }
}