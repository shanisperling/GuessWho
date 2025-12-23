package com.example.guesswho2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

public class SplashActivity extends Activity {

    LinearLayout splash_ll;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        splash_ll = findViewById(R.id.splash_ll);
        splash_ll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.setIsGuess(SplashActivity.this, false);
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
        });
    }
}
