package com.example.guesswho2;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class YesNoQuestionDialog extends DialogFragment {
    public interface Listener{
        void onSendAnswer(boolean isTrue);
    }

    private Listener listener;
    private Context context;

    public YesNoQuestionDialog(Listener listener, Context context) {
        this.listener = listener;
        this.context = context;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            view = getLayoutInflater().inflate(R.layout.dialog_question_yes_no, null);
        }

        Button yesBtn = view.findViewById(R.id.yes_btn);
        Button noBtn = view.findViewById(R.id.no_btn);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setView(view)
                .create();

        yesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dismiss();
            }
        });

        noBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        return dialog;


    }
}
