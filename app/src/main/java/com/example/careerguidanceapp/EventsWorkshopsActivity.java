package com.example.careerguidanceapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class EventsWorkshopsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EventsAdapter adapter;
    List<Event> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events_workshops);

        recyclerView = findViewById(R.id.recyclerEvents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Sample static events (Firebase integration can be added later)
        eventList = new ArrayList<>();
        eventList.add(new Event(
                "AI & Machine Learning Workshop",
                "25th Aug 2025, 10:00 AM - Online",
                "Hosted by Google AI",
                "Learn about the latest trends in AI & ML.",
                "https://ai.google/events"
        ));
        eventList.add(new Event(
                "Career Fair 2025",
                "30th Sept 2025, 9:00 AM - Mumbai",
                "Organized by NASSCOM",
                "Meet top recruiters and explore career opportunities.",
                "https://nasscom.in/careerfair"
        ));
        eventList.add(new Event(
                "Resume Building Webinar",
                "10th Oct 2025, 5:00 PM - Zoom",
                "Hosted by LinkedIn Experts",
                "Tips and tricks for creating a winning resume.",
                "https://linkedin.com/events"
        ));

        adapter = new EventsAdapter(this, eventList, event -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(event.getLink()));
            startActivity(browserIntent);
        });
        recyclerView.setAdapter(adapter);
    }
}
