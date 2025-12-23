package com.example.guesswho2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.Nullable;

public class EnterPinCodeActivity extends Activity {

    ImageView backIv;
    EditText enterPinEt;
    Button startGameBtn;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_pin_code);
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
                startActivity(new Intent(EnterPinCodeActivity.this, GameActivity.class));
            }
        });
    }

    private void initViews() {
        backIv = findViewById(R.id.back_iv);
        enterPinEt = findViewById(R.id.enter_pin_et);
        startGameBtn = findViewById(R.id.start_game_btn);
    }
}
