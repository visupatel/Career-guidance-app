package com.example.careerguidanceapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CareerAdapter extends RecyclerView.Adapter<CareerAdapter.CareerViewHolder> {

    private Context context;
    private List<Career> careerList;

    public CareerAdapter(Context context, List<Career> careerList) {
        this.context = context;
        this.careerList = careerList;
    }

    @NonNull
    @Override
    public CareerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_career, parent, false);
        return new CareerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CareerViewHolder holder, int position) {
        Career career = careerList.get(position);
        holder.title.setText(career.getTitle());
        holder.image.setImageResource(career.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, CareerDetailsActivity.class);
            intent.putExtra("title", career.getTitle());
            intent.putExtra("description", career.getDescription());
            intent.putExtra("skills", career.getSkills());
            intent.putExtra("salary", career.getSalary());
            intent.putExtra("imageResId", career.getImageResId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return careerList.size();
    }

    public static class CareerViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        ImageView image;

        public CareerViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textCareerTitle);
            image = itemView.findViewById(R.id.imageCareer);
        }
    }
}
