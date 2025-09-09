package com.example.careerguidanceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class HomeActivity extends AppCompatActivity {

    MaterialCardView cardExplore, cardSkills, cardTests, cardJobs, cardInterview, cardSaved, cardEvents, cardProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize cards
        cardExplore = findViewById(R.id.cardExplore);
        cardSkills = findViewById(R.id.cardSkills);
        cardTests = findViewById(R.id.cardTests);
        cardJobs = findViewById(R.id.cardJobs);
        cardInterview = findViewById(R.id.cardInterview);
        cardSaved = findViewById(R.id.cardSaved);
        cardEvents = findViewById(R.id.cardEvents);
        cardProfile = findViewById(R.id.cardProfile);

        // Set click listeners for each card

        cardExplore.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Explore Careers
            startActivity(new Intent(HomeActivity.this, ExploreCareersActivity.class));
        });

        cardSkills.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Skill Development
            startActivity(new Intent(HomeActivity.this, SkillDevelopmentActivity.class));
        });


        cardTests.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Career Tests
            startActivity(new Intent(HomeActivity.this, CareerTestsActivity.class));
        });

        cardJobs.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Job Search
            startActivity(new Intent(HomeActivity.this, JobSearchActivity.class));
        });

        cardInterview.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Interview Tips
            startActivity(new Intent(HomeActivity.this, InterviewTipsActivity.class));
        });

        cardSaved.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Saved Careers
            startActivity(new Intent(HomeActivity.this, SavedCareersActivity.class));
        });

        cardEvents.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Events & Workshops
            startActivity(new Intent(HomeActivity.this, EventsWorkshopsActivity.class));
        });

        cardProfile.setOnClickListener(v -> {
            // TODO: Replace with actual Activity class for Profile
            startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
        });
    }
}
