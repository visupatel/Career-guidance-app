package com.example.careerguidanceapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SavedCareersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SavedCareerAdapter adapter;
    List<SavedCareer> savedCareers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_careers);

        recyclerView = findViewById(R.id.recyclerSavedCareers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Example static data (Later: fetch from Firebase/Room DB)
        savedCareers = new ArrayList<>();
        savedCareers.add(new SavedCareer(
                "Software Engineer",
                "Google",
                "Build apps, systems, and solutions.",
                "₹ 12-18 LPA",
                "Full-time",
                "https://careers.google.com"
        ));
        savedCareers.add(new SavedCareer(
                "Data Scientist",
                "TCS",
                "Analyze and interpret complex data for decision making.",
                "₹ 8-14 LPA",
                "Full-time",
                "https://www.tcs.com/careers"
        ));
        savedCareers.add(new SavedCareer(
                "Web Developer",
                "Infosys",
                "Create modern and responsive websites.",
                "₹ 6-10 LPA",
                "Internship",
                "https://www.infosys.com/careers"
        ));

        adapter = new SavedCareerAdapter(this, savedCareers, new SavedCareerAdapter.OnItemClickListener() {
            @Override
            public void onApplyClick(String link) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
                startActivity(browserIntent);
            }

            @Override
            public void onShareClick(SavedCareer career) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Career Suggestion");
                shareIntent.putExtra(Intent.EXTRA_TEXT,
                        "Check this career: " + career.getTitle() +
                                " at " + career.getCompany() +
                                " (" + career.getType() + ")\n" +
                                "Salary: " + career.getSalary() + "\n" +
                                "Details: " + career.getLink());
                startActivity(Intent.createChooser(shareIntent, "Share via"));
            }

            @Override
            public void onRemoveClick(SavedCareer career) {
                savedCareers.remove(career);
                adapter.notifyDataSetChanged();
                Toast.makeText(SavedCareersActivity.this, "Removed from saved", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);
    }
}
