package com.example.guesswho2;

import android.graphics.drawable.Drawable;

public class CardItem {
    public int cardImage;
    public String cardName;
    public boolean isClicked;
    public boolean isGuessed;

    public CardItem(String cardName, int cardImage, boolean isClicked, boolean isGuessed) {
        this.cardImage = cardImage;
        this.cardName = cardName;
        this.isClicked = isClicked;
        this.isGuessed = isGuessed;
    }
}
