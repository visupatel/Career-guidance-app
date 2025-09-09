package com.example.careerguidanceapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ExploreCareersActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    CareerAdapter careerAdapter;
    List<Career> careerList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore_careers);

        recyclerView = findViewById(R.id.recyclerViewCareers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        careerList = new ArrayList<>();
        careerList.add(new Career(
                "Software Engineer",
                "Designs, develops, and maintains software applications.",
                "Java, Python, Problem-Solving, Data Structures",
                "₹5-12 LPA",
                R.drawable.img));

        careerList.add(new Career(
                "Data Scientist",
                "Analyzes and interprets complex data to help companies make decisions.",
                "Python, Machine Learning, Statistics, SQL",
                "₹8-20 LPA",
                R.drawable.img_2));

        careerList.add(new Career(
                "UI/UX Designer",
                "Creates user-friendly and attractive interfaces for apps and websites.",
                "Figma, Adobe XD, Creativity, Design Thinking",
                "₹4-10 LPA",
                R.drawable.img_3));

        careerList.add(new Career(
                "Civil Engineer",
                "Plans and designs infrastructure projects like roads, bridges, and buildings.",
                "AutoCAD, Project Management, Structural Analysis",
                "₹3-8 LPA",
                R.drawable.img_4));

        careerList.add(new Career(
                "Chartered Accountant",
                "Handles financial auditing, taxation, and accounting for businesses.",
                "Accounting, Tax Laws, Analytical Thinking",
                "₹6-15 LPA",
                R.drawable.img_5));

        careerList.add(new Career(
                "Doctor",
                "Diagnoses and treats patients to maintain or restore health.",
                "Medical Knowledge, Empathy, Communication Skills",
                "₹6-20 LPA",
                R.drawable.img_1));

        careerList.add(new Career(
                "Teacher",
                "Educates students in schools, colleges, or universities.",
                "Subject Expertise, Patience, Communication Skills",
                "₹3-8 LPA",
                R.drawable.img_6));

        careerList.add(new Career(
                "Entrepreneur",
                "Starts and manages their own business venture.",
                "Business Skills, Leadership, Risk Management",
                "Varies",
                R.drawable.img_7));

        careerList.add(new Career(
                "Mechanical Engineer",
                "Designs, develops, and tests mechanical systems.",
                "CAD, Manufacturing, Thermodynamics",
                "₹4-10 LPA",
                R.drawable.img_8));

        careerList.add(new Career(
                "Digital Marketer",
                "Promotes products and services using online platforms.",
                "SEO, Social Media Marketing, Analytics",
                "₹3-7 LPA",
                R.drawable.img_9));

        // Add more careers here as you like

        careerAdapter = new CareerAdapter(this, careerList);
        recyclerView.setAdapter(careerAdapter);
    }
}
