package com.example.guesswho2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

public class LoginActivity extends Activity {
    Button createGameBtn;
    Button loginGameBtn;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        initView();
        setListeners();
    }

    private void setListeners() {
        createGameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, EnterPinCodeActivity.class));
            }
        });

        loginGameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, EnterPinCodeActivity.class));
            }
        });
    }

    private void initView() {
        createGameBtn = findViewById(R.id.create_game_btn);
        loginGameBtn = findViewById(R.id.login_game_btn);
    }
}
