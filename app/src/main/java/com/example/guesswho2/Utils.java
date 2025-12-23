package com.example.guesswho2;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

public class Utils {
    public static boolean getIsGuess(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("GuessWhoPref", MODE_PRIVATE);
        return prefs.getBoolean("isGuess", false);
    }

    public static void setIsGuess(Context context, boolean isGuess) {
        SharedPreferences prefs = context.getSharedPreferences("GuessWhoPref", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("isGuess", isGuess);
        editor.apply();
    }
}
