package com.example.guesswho2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class CreateGameActivity extends Activity {

    ImageView backIv;
    TextView pinCodeTv;
    Button startGameBtn;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_game);
        initViews();
        setListeners();
    }

    private void setListeners() {
        backIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        startGameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CreateGameActivity.this, GameActivity.class));
            }
        });
    }

    private void initViews() {
        backIv = findViewById(R.id.back_iv);
        pinCodeTv = findViewById(R.id.pin_code_tv);
        startGameBtn = findViewById(R.id.start_game_btn);
    }
}
