package com.example.careerguidanceapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.EventViewHolder> {

    private Context context;
    private List<Event> eventList;
    private OnRegisterClickListener listener;

    public interface OnRegisterClickListener {
        void onRegisterClick(Event event);
    }

    public EventsAdapter(Context context, List<Event> eventList, OnRegisterClickListener listener) {
        this.context = context;
        this.eventList = eventList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = eventList.get(position);
        holder.textTitle.setText(event.getTitle());
        holder.textDateTime.setText(event.getDateTime());
        holder.textOrganizer.setText(event.getOrganizer());
        holder.textDescription.setText(event.getDescription());

        holder.btnRegister.setOnClickListener(v -> listener.onRegisterClick(event));
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textDateTime, textOrganizer, textDescription;
        Button btnRegister;
        MaterialCardView cardView;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textEventTitle);
            textDateTime = itemView.findViewById(R.id.textEventDateTime);
            textOrganizer = itemView.findViewById(R.id.textEventOrganizer);
            textDescription = itemView.findViewById(R.id.textEventDescription);
            btnRegister = itemView.findViewById(R.id.btnRegister);
            cardView = itemView.findViewById(R.id.cardEvent);
        }
    }
}
