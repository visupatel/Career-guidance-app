package com.example.careerguidanceapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SkillAdapter extends RecyclerView.Adapter<SkillAdapter.SkillViewHolder> {

    private Context context;
    private List<Skill> skillList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Skill skill);
    }

    public SkillAdapter(Context context, List<Skill> skillList, OnItemClickListener listener) {
        this.context = context;
        this.skillList = skillList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SkillViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_skill, parent, false);
        return new SkillViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SkillViewHolder holder, int position) {
        Skill skill = skillList.get(position);
        holder.name.setText(skill.getName());
        holder.description.setText(skill.getDescription());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(skill);
            }
        });
    }

    @Override
    public int getItemCount() {
        return skillList.size();
    }

    static class SkillViewHolder extends RecyclerView.ViewHolder {
        TextView name, description;

        public SkillViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textSkillName);
            description = itemView.findViewById(R.id.textSkillDescription);
        }
    }
}
