package com.example.careerguidanceapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class JobSearchActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    JobAdapter jobAdapter;
    List<JobModel> jobList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_search);

        recyclerView = findViewById(R.id.recyclerJobs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        jobList = new ArrayList<>();

        // 🔹 Jobs with more details
        jobList.add(new JobModel("Software Engineer", "Google", "Bangalore",
                "https://careers.google.com", "Full-time", "₹ 12-18 LPA"));

        jobList.add(new JobModel("Data Analyst", "TCS", "Mumbai",
                "https://www.tcs.com/careers", "Internship", "₹ 20,000/month"));

        jobList.add(new JobModel("Web Developer", "Infosys", "Pune",
                "https://www.infosys.com/careers", "Full-time", "₹ 6-10 LPA"));

        jobList.add(new JobModel("Civil Engineer", "L&T", "Ahmedabad",
                "https://www.larsentoubro.com/careers", "Contract", "₹ 4-6 LPA"));

        jobList.add(new JobModel("AI/ML Engineer", "Microsoft", "Hyderabad",
                "https://careers.microsoft.com", "Full-time", "₹ 15-25 LPA"));

        jobList.add(new JobModel("UI/UX Designer", "Zoho", "Chennai",
                "https://careers.zoho.com", "Full-time", "₹ 5-8 LPA"));

        jobAdapter = new JobAdapter(jobList, job -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(job.getApplyLink()));
            startActivity(intent);
        });

        recyclerView.setAdapter(jobAdapter);
    }
}
