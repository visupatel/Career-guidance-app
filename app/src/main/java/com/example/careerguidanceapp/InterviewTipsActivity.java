package com.example.careerguidanceapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class InterviewTipsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<InterviewTipModel> tipList;
    InterviewTipAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interview_tips);

        recyclerView = findViewById(R.id.recyclerInterviewTips);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tipList = new ArrayList<>();
        loadTips();

        adapter = new InterviewTipAdapter(this, tipList);
        recyclerView.setAdapter(adapter);
    }

    private void loadTips() {
        tipList.add(new InterviewTipModel("🔍 Research the Company",
                "Explore the company’s mission, vision, and products before the interview.",
                "https://www.youtube.com/watch?v=u3v3xFrOJLs"));

        tipList.add(new InterviewTipModel("💬 Practice Common Questions",
                "Prepare for HR and technical interview questions with sample answers.",
                "https://www.youtube.com/watch?v=U0YdO6zGSHk"));

        tipList.add(new InterviewTipModel("🗣️ Improve Communication",
                "Speak clearly and confidently. Practice with friends or in front of a mirror.",
                "https://www.youtube.com/watch?v=icudf_w_pqU"));

        tipList.add(new InterviewTipModel("👔 Dress Professionally",
                "First impressions matter. Choose neat, formal attire for the interview.",
                "https://www.youtube.com/watch?v=QLqTYtka2Vg"));
    }
}
