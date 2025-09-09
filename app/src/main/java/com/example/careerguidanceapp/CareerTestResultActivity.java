package com.example.careerguidanceapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CareerTestResultActivity extends AppCompatActivity {

    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_test_result);

        txtResult = findViewById(R.id.txtResult);

        int tech = getIntent().getIntExtra("tech", 0);
        int medical = getIntent().getIntExtra("medical", 0);
        int arts = getIntent().getIntExtra("arts", 0);
        int business = getIntent().getIntExtra("business", 0);

        String result;
        if (tech >= medical && tech >= arts && tech >= business) {
            result = "You are best suited for a career in Technology (e.g., Software Engineer, Data Scientist).";
        } else if (medical >= tech && medical >= arts && medical >= business) {
            result = "You are best suited for a career in Medical field (e.g., Doctor, Nurse).";
        } else if (arts >= tech && arts >= medical && arts >= business) {
            result = "You are best suited for a career in Arts/Design (e.g., Graphic Designer, Artist).";
        } else {
            result = "You are best suited for a career in Business/Management (e.g., Manager, Entrepreneur).";
        }

        txtResult.setText(result);
    }
}
