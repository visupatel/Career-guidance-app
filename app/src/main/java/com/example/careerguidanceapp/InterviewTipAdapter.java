package com.example.careerguidanceapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class InterviewTipAdapter extends RecyclerView.Adapter<InterviewTipAdapter.TipViewHolder> {

    private ArrayList<InterviewTipModel> tipList;
    private Context context;

    public InterviewTipAdapter(Context context, ArrayList<InterviewTipModel> tipList) {
        this.context = context;
        this.tipList = tipList;
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_interview_tip, parent, false);
        return new TipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        InterviewTipModel tip = tipList.get(position);

        holder.txtTipTitle.setText(tip.getTitle());
        holder.txtTipDesc.setText(tip.getDescription());

        holder.btnWatchVideo.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(tip.getVideoLink()));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tipList.size();
    }

    public static class TipViewHolder extends RecyclerView.ViewHolder {
        TextView txtTipTitle, txtTipDesc;
        Button btnWatchVideo;

        public TipViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTipTitle = itemView.findViewById(R.id.txtTipTitle);
            txtTipDesc = itemView.findViewById(R.id.txtTipDesc);
            btnWatchVideo = itemView.findViewById(R.id.btnWatchVideo);
        }
    }
}
