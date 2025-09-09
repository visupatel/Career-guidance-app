package com.example.careerguidanceapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SavedCareerAdapter extends RecyclerView.Adapter<SavedCareerAdapter.ViewHolder> {

    private Context context;
    private List<SavedCareer> careerList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onApplyClick(String link);
        void onShareClick(SavedCareer career);
        void onRemoveClick(SavedCareer career);
    }

    public SavedCareerAdapter(Context context, List<SavedCareer> careerList, OnItemClickListener listener) {
        this.context = context;
        this.careerList = careerList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_saved_career, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SavedCareer career = careerList.get(position);

        holder.title.setText(career.getTitle());
        holder.company.setText(career.getCompany());
        holder.description.setText(career.getDescription());
        holder.salary.setText("Salary: " + career.getSalary());
        holder.type.setText("Type: " + career.getType());

        holder.btnApply.setOnClickListener(v -> listener.onApplyClick(career.getLink()));
        holder.btnShare.setOnClickListener(v -> listener.onShareClick(career));
        holder.btnRemove.setOnClickListener(v -> listener.onRemoveClick(career));
    }

    @Override
    public int getItemCount() {
        return careerList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, company, description, salary, type;
        Button btnApply, btnShare, btnRemove;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textTitle);
            company = itemView.findViewById(R.id.textCompany);
            description = itemView.findViewById(R.id.textDescription);
            salary = itemView.findViewById(R.id.textSalary);
            type = itemView.findViewById(R.id.textType);
            btnApply = itemView.findViewById(R.id.btnApply);
            btnShare = itemView.findViewById(R.id.btnShare);
            btnRemove = itemView.findViewById(R.id.btnRemove);
        }
    }
}
