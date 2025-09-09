package com.example.careerguidanceapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {

    public interface OnJobClickListener {
        void onJobClick(JobModel job);
    }

    private List<JobModel> jobList;
    private OnJobClickListener listener;

    public JobAdapter(List<JobModel> jobList, OnJobClickListener listener) {
        this.jobList = jobList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_job, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        JobModel job = jobList.get(position);
        holder.title.setText(job.getTitle());
        holder.company.setText(job.getCompany());
        holder.location.setText("📍 " + job.getLocation());
        holder.jobType.setText("💼 " + job.getJobType());
        holder.salary.setText("💰 " + job.getSalary());

        holder.cardView.setOnClickListener(v -> listener.onJobClick(job));
    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    public static class JobViewHolder extends RecyclerView.ViewHolder {
        TextView title, company, location, jobType, salary;
        CardView cardView;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txtTitle);
            company = itemView.findViewById(R.id.txtCompany);
            location = itemView.findViewById(R.id.txtLocation);
            jobType = itemView.findViewById(R.id.txtJobType);
            salary = itemView.findViewById(R.id.txtSalary);
            cardView = itemView.findViewById(R.id.cardJob);
        }
    }
}
