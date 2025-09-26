package com.example.dhruv;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class quiz extends AppCompatActivity {
    TextView tvDetails, tvDetails2, tvGoToNext;
    RadioGroup q1, q2, q3;
    Button btnSubmitQuiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvDetails = findViewById(R.id.tvDetails);
        tvDetails2 = findViewById(R.id.tvDetails2);
        tvGoToNext = findViewById(R.id.tvGoToNext);
        q1 = findViewById(R.id.q1);
        q2 = findViewById(R.id.q2);
        q3 = findViewById(R.id.q3);
        btnSubmitQuiz = findViewById(R.id.btnSubmitQuiz);

        String name = getIntent().getStringExtra("username");
        String roll = getIntent().getStringExtra("rollno");
        tvDetails.setText("Name: " + name + "\nRoll No: " + roll);

        btnSubmitQuiz.setOnClickListener(v -> {
            int score = 0;
            if (q1.getCheckedRadioButtonId() == R.id.q12) score++;
            if (q2.getCheckedRadioButtonId() == R.id.q21) score++;
            if (q3.getCheckedRadioButtonId() == R.id.q33) score++;

            tvDetails2.setText("Your Score: " + score + "/3");

            DBHelper dbHelper = new DBHelper(this);
            boolean inserted = dbHelper.insertResult(name, roll, score);

            Toast.makeText(this, inserted ? "Quiz submitted successfully" : "Submit failed", Toast.LENGTH_SHORT).show();
        });

        tvGoToNext.setOnClickListener(v -> startActivity(new Intent(this, third.class)));
    }
}
