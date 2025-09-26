package com.example.dhruv;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class third extends AppCompatActivity {
    TextView tvResult;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        tvResult = findViewById(R.id.tvResult);
        btnLogout = findViewById(R.id.btnLogout);

        DBHelper dbHelper = new DBHelper(this);
        Cursor cursor = dbHelper.getAllResults();

        StringBuilder resultBuilder = new StringBuilder();
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NAME));
                String roll = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_ROLL));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COL_SCORE));

                resultBuilder.append("Name: ").append(name)
                        .append("\nRoll No: ").append(roll)
                        .append("\nScore: ").append(score).append("/3\n\n");
            } while (cursor.moveToNext());
        } else {
            resultBuilder.append("No records found.");
        }
        cursor.close();

        tvResult.setText(resultBuilder.toString());

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
