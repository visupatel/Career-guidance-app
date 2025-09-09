package com.example.careerguidanceapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CareerTestsActivity extends AppCompatActivity {

    TextView txtQuestion;
    RadioGroup radioGroup;
    RadioButton option1, option2, option3, option4;
    Button btnNext;

    int currentQuestion = 0;
    int scoreTech = 0, scoreMedical = 0, scoreArts = 0, scoreBusiness = 0;

    String[] questions = {
            "What subject do you enjoy the most?",
            "Which activity do you prefer?",
            "What type of work environment do you like?",
            "Which skill do you feel strongest in?"
    };

    String[][] options = {
            {"Maths/Computer", "Biology", "Drawing/Design", "Economics"},
            {"Coding projects", "Helping patients", "Creating art", "Managing events"},
            {"Tech office", "Hospital", "Studio", "Corporate office"},
            {"Problem-solving", "Empathy", "Creativity", "Leadership"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_tests);

        txtQuestion = findViewById(R.id.txtQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        btnNext = findViewById(R.id.btnNext);

        loadQuestion();

        btnNext.setOnClickListener(v -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                return; // no option selected
            }

            RadioButton selected = findViewById(selectedId);
            String answer = selected.getText().toString();

            // scoring logic
            if (answer.contains("Maths") || answer.contains("Coding") || answer.contains("Tech")) {
                scoreTech++;
            } else if (answer.contains("Biology") || answer.contains("Hospital") || answer.contains("patients")) {
                scoreMedical++;
            } else if (answer.contains("Drawing") || answer.contains("Art") || answer.contains("Creativity")) {
                scoreArts++;
            } else if (answer.contains("Economics") || answer.contains("Managing") || answer.contains("Leadership")) {
                scoreBusiness++;
            }

            currentQuestion++;
            if (currentQuestion < questions.length) {
                loadQuestion();
            } else {
                // go to result page
                Intent intent = new Intent(CareerTestsActivity.this, CareerTestResultActivity.class);
                intent.putExtra("tech", scoreTech);
                intent.putExtra("medical", scoreMedical);
                intent.putExtra("arts", scoreArts);
                intent.putExtra("business", scoreBusiness);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        txtQuestion.setText(questions[currentQuestion]);
        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
        option4.setText(options[currentQuestion][3]);
        radioGroup.clearCheck();
    }
}
