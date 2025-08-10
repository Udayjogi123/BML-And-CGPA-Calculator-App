package com.example.bmlcgpacalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioButton radioBml, radioCgpa;
    LinearLayout bmlSection, cgpaSection;
    EditText heightInput, weightInput;
    Button btnCalculateBml;
    TextView bmlResult;

    EditText subject1, subject2, subject3, subject4, subject5;
    Button btnCalculateCgpa;
    TextView cgpaResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mode switch
        radioBml = findViewById(R.id.radioBml);
        radioCgpa = findViewById(R.id.radioCgpa);
        bmlSection = findViewById(R.id.bmlSection);
        cgpaSection = findViewById(R.id.cgpaSection);

        // BML widgets
        heightInput = findViewById(R.id.heightInput);
        weightInput = findViewById(R.id.weightInput);
        btnCalculateBml = findViewById(R.id.btnCalculateBml);
        bmlResult = findViewById(R.id.bmlResult);

        // CGPA widgets
        subject1 = findViewById(R.id.subject1);
        subject2 = findViewById(R.id.subject2);
        subject3 = findViewById(R.id.subject3);
        subject4 = findViewById(R.id.subject4);
        subject5 = findViewById(R.id.subject5);
        btnCalculateCgpa = findViewById(R.id.btnCalculateCgpa);
        cgpaResult = findViewById(R.id.cgpaResult);

        // Toggle Sections
        radioBml.setOnClickListener(v -> {
            bmlSection.setVisibility(View.VISIBLE);
            cgpaSection.setVisibility(View.GONE);
        });

        radioCgpa.setOnClickListener(v -> {
            cgpaSection.setVisibility(View.VISIBLE);
            bmlSection.setVisibility(View.GONE);
        });

        // Calculate BML
        btnCalculateBml.setOnClickListener(v -> {
            String heightStr = heightInput.getText().toString();
            String weightStr = weightInput.getText().toString();

            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please enter height and weight", Toast.LENGTH_SHORT).show();
                return;
            }

            double height = Double.parseDouble(heightStr);
            double weight = Double.parseDouble(weightStr);
            double bml = weight / (height * height);

            bmlResult.setText("BML: " + String.format("%.2f", bml));
        });

        // Calculate CGPA
        btnCalculateCgpa.setOnClickListener(v -> {
            try {
                double s1 = Double.parseDouble(subject1.getText().toString());
                double s2 = Double.parseDouble(subject2.getText().toString());
                double s3 = Double.parseDouble(subject3.getText().toString());
                double s4 = Double.parseDouble(subject4.getText().toString());
                double s5 = Double.parseDouble(subject5.getText().toString());

                double cgpa = (s1 + s2 + s3 + s4 + s5) / 5.0;
                cgpaResult.setText("CGPA: " + String.format("%.2f", cgpa));

            } catch (Exception e) {
                Toast.makeText(this, "Please enter all grades", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
