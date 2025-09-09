package com.example.careerguidanceapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CareerDetailsActivity extends AppCompatActivity {

    TextView titleText, descriptionText, skillsText, salaryText;
    ImageView careerImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_details);

        titleText = findViewById(R.id.careerTitle);
        descriptionText = findViewById(R.id.careerDescription);
        skillsText = findViewById(R.id.careerSkills);
        salaryText = findViewById(R.id.careerSalary);
        careerImage = findViewById(R.id.careerImage);

        String title = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");
        String skills = getIntent().getStringExtra("skills");
        String salary = getIntent().getStringExtra("salary");
        int imageResId = getIntent().getIntExtra("imageResId", 0);

        titleText.setText(title);
        descriptionText.setText(description);
        skillsText.setText("Skills Required: " + skills);
        salaryText.setText("Average Salary: " + salary);
        careerImage.setImageResource(imageResId);
    }
}
