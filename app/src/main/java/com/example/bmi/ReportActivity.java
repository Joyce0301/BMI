//student id:59325882 SHI Yuanxi
package com.example.bmi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Get passed data
        double bmi = getIntent().getDoubleExtra("BMI_VALUE", 0.0);
        String category = getIntent().getStringExtra("BMI_CATEGORY");

        // Initialize view components
        ImageView bmiIcon = findViewById(R.id.imageView);
        TextView bmiValueText = findViewById(R.id.bmiValueText);
        TextView bmiCommentText = findViewById(R.id.bmiCommentText);

        // Set BMI value
        bmiValueText.setText(String.format("Your BMI value is %.2f", bmi));

        // Apply warning-specific design based on category
        boolean isWarning = bmi < 15.0 || bmi > 35.0;
        if (isWarning) {
            bmiValueText.setTextColor(Color.RED);
            bmiValueText.setBackgroundColor(Color.parseColor("#FFE0E0")); // Light red background
            bmiCommentText.setTextColor(Color.RED);
            bmiCommentText.setBackgroundColor(Color.parseColor("#FFE0E0"));
            bmiIcon.setImageResource(R.mipmap.ic_launcher); // Default, replace with warning if available
        } else {
            bmiValueText.setTextColor(Color.BLACK);
            bmiValueText.setBackgroundColor(Color.TRANSPARENT);
            bmiCommentText.setTextColor(Color.DKGRAY);
            bmiCommentText.setBackgroundColor(Color.TRANSPARENT);
            bmiIcon.setImageResource(R.mipmap.ic_launcher);
        }

        // Set category comment
        bmiCommentText.setText(category);
    }
}