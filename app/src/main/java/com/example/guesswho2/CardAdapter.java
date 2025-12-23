package com.example.guesswho2;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.VH> {

    public interface OnItemClick{
        void onClick(CardItem cardItem, int position);
        void onGuess(CardItem cardItem, int position);
    }

    private ArrayList<CardItem> items;
    private final OnItemClick onItemClick;
    private final Context context;


    public CardAdapter(ArrayList<CardItem> list, OnItemClick onItemClick, Context context) {
        this.context = context;
        this.items = list;
        this.onItemClick = onItemClick;
    }

    public void setList(ArrayList<CardItem> list) {
        this.items = list;
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;
        MaterialCardView cardView;

        VH(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.card_iv);
            name = itemView.findViewById(R.id.card_name_tv);
            cardView = itemView.findViewById(R.id.card_view);
        }

        void bind(final CardItem item, final OnItemClick onItemClick, int position, Context context) {
            cardView.setStrokeWidth(item.isGuessed ? 4 : 0);
            image.setImageResource(item.cardImage);
            name.setText(item.cardName);
            itemView.setOnClickListener(v -> {
                boolean isGuess = Utils.getIsGuess(context);
                if (!isGuess) {
                    cardView.setAlpha(item.isClicked ? 1f : 0.2f);
                    onItemClick.onClick(item, position);
                }
                else {
                    if(item.isClicked) {
                        Toast.makeText(itemView.getContext(), "עליך לבחור ניחוש מבין הקלפים הגלויים", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        cardView.setStrokeWidth(item.isGuessed ? 0 : 4);
                        onItemClick.onGuess(item, position);
                    }

                }

            });
        }
    }


    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.card_item, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        holder.bind(items.get(position), onItemClick, position, context);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

}
