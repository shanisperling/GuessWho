package com.example.guesswho2;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {

    RecyclerView cardsRv;
    CardAdapter cardsAdapter;
    AppCompatButton askQuestionBtn;
    AppCompatButton guessBtn;
    AppCompatButton finishBtn;
    private boolean isGuess;
    private ArrayList<CardItem> cards;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        initViews();
        setListeners();
    }

    private void setListeners() {
        askQuestionBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openQuestionBottomSheet();
            }
        });
        guessBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.setIsGuess(GameActivity.this, true);
                guessBtn.setVisibility(GONE);
                askQuestionBtn.setVisibility(GONE);
                finishBtn.setVisibility(VISIBLE);
            }
        });
        finishBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isGuess) {
                    // שלח ל-האם הצליח לנחש נכןם או לא
                }
                else {
                    guessBtn.setVisibility(VISIBLE);
                    askQuestionBtn.setVisibility(VISIBLE);
                    finishBtn.setVisibility(GONE);

                    // שליחה ל-db שסיימתי את התור שלי
                }
                isGuess = false;
                Utils.setIsGuess(GameActivity.this, false);

            }
        });
    }

    private void initViews() {
        cards = getCards();
        cardsRv = findViewById(R.id.cards_rv);
        cardsRv.setLayoutManager(new GridLayoutManager(this, 4));
        cardsAdapter = new CardAdapter(cards, new CardAdapter.OnItemClick() {
            @Override
            public void onClick(CardItem cardItem, int position) {
                cardItem.isClicked = !cardItem.isClicked;
                cards.set(position, cardItem);
                cardsAdapter.setList(cards);
            }

            @Override
            public void onGuess(CardItem cardItem,  int position) {
                cardItem.isGuessed = !cardItem.isGuessed;
                cards.set(position, cardItem);
                cardsAdapter.setList(cards);
            }
        }, GameActivity.this);
        cardsRv.setAdapter(cardsAdapter);
        guessBtn = findViewById(R.id.guess_btn);
        askQuestionBtn = findViewById(R.id.ask_question_btn);
        finishBtn = findViewById(R.id.finish_btn);
    }

    private void openQuestionBottomSheet() {
        new QuestionBottomSheet().show(getSupportFragmentManager(), "QuestionBottomSheet");

    }

    private ArrayList<CardItem> getCards() {
        ArrayList<CardItem> list = new ArrayList<>();
        list.add(new CardItem( "השומר ממקס סטוק", R.drawable.card1, false, false));
        list.add(new CardItem( "אור", R.drawable.card2, false, false));
        list.add(new CardItem( "חן במטבח", R.drawable.card3, false, false));
        list.add(new CardItem( "מריאנה", R.drawable.card4, false, false));
        list.add(new CardItem( "Daddy", R.drawable.card5, false, false));
        list.add(new CardItem( "Zeida", R.drawable.card6, false, false));
        list.add(new CardItem( "בובה", R.drawable.card7, false, false));
        list.add(new CardItem( "Great Zeida", R.drawable.card8, false, false));
        list.add(new CardItem( "מריה המנקה", R.drawable.card9, false, false));
        list.add(new CardItem( "חיה", R.drawable.card10, false, false));
        list.add(new CardItem( "רועי", R.drawable.card11, false, false));
        list.add(new CardItem( "שי", R.drawable.card12, false, false));
        list.add(new CardItem( "טריני", R.drawable.card13, false, false));
        list.add(new CardItem( "תמר", R.drawable.card14, false, false));
        list.add(new CardItem( "נורית", R.drawable.card15, false, false));
        list.add(new CardItem( "Rochelle Smith", R.drawable.card16, false, false));
        list.add(new CardItem( "Auntie Eve", R.drawable.card17, false, false));
        list.add(new CardItem( "דליה שרייבר", R.drawable.card18, false, false));
        list.add(new CardItem( "אבנר", R.drawable.card19, false, false));
        list.add(new CardItem( "Auntie Stella", R.drawable.card20, false, false));
        list.add(new CardItem( "טובה קוסמטיקס", R.drawable.card21, false, false));
        list.add(new CardItem( "אלקה הגננת", R.drawable.card22, false, false));
        list.add(new CardItem( "ברוך ברגר", R.drawable.card23, false, false));
        list.add(new CardItem( "מרים משיח", R.drawable.card24, false, false));

        return list;
    }
}
