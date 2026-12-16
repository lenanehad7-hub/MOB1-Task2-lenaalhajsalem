package com.example.affirmationsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final Context context;
    private final List<Affirmation> dataset;

    public AffirmationAdapter(Context context, List<Affirmation> dataset) {
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_affirmation, parent, false);
        return new AffirmationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation affirmation = dataset.get(position);
        holder.imageView.setImageResource(affirmation.getImageResourceId());
        holder.textView.setText(context.getString(affirmation.getStringResourceId()));
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.item_image);
            textView = itemView.findViewById(R.id.item_title);
        }
    }
}