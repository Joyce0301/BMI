//student id:59325882 SHI Yuanxi
package com.example.bmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AlertDialog;

import android.widget.Toast;


import android.view.Menu;
import android.view.MenuItem;
import android.view.ContextMenu;

import androidx.appcompat.widget.Toolbar;
public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar); // enhance option menu

        EditText ageInput = findViewById(R.id.ageInput);
        RadioGroup genderGroup = findViewById(R.id.genderGroup);
        EditText heightInput = findViewById(R.id.heightInput);
        EditText weightInput = findViewById(R.id.weightInput);
        Button calculateButton = findViewById(R.id.calculateButton);
        Button aboutButton = findViewById(R.id.aboutButton); // ✅ new button
        TextView resultText = findViewById(R.id.resultText);

        registerForContextMenu(resultText); // enhance context menu

        // ✅ 计算按钮逻辑
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ageStr = ageInput.getText().toString();
                String heightStr = heightInput.getText().toString();
                String weightStr = weightInput.getText().toString();

                // -------- Toast & Snackbar 提示 --------
                if (heightStr.isEmpty() || weightStr.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Height and Weight cannot be empty",
                            Toast.LENGTH_SHORT).show(); // 🍞 Toast 提示

                    Snackbar.make(v,
                            "Please enter both Height and Weight",
                            Snackbar.LENGTH_LONG).show(); // 🍫 Snackbar 提示
                    return;
                }

                if (!ageStr.isEmpty() && genderGroup.getCheckedRadioButtonId() != -1) {
                    try {
                        int age = Integer.parseInt(ageStr);
                        double height = Double.parseDouble(heightStr);
                        double weight = Double.parseDouble(weightStr);

                        if (height > 0 && weight > 0 && age > 0) {
                            double bmi = weight / (height * height);
                            String category = getBMICategory(age, bmi, genderGroup.getCheckedRadioButtonId() == R.id.maleRadio ? "male" : "female");

                            resultText.setText(String.format("BMI: %.2f (%s)", bmi, category));

                            Intent intent = new Intent(MainActivity.this, ReportActivity.class);
                            intent.putExtra("BMI_VALUE", bmi);
                            intent.putExtra("BMI_CATEGORY", category);
                            startActivity(intent);
                        } else {
                            resultText.setText("Invalid input: Values must be positive");
                        }
                    } catch (NumberFormatException e) {
                        resultText.setText("Please enter valid numbers");
                    }
                } else {
                    resultText.setText("Please enter all information");
                }
            }
        });

        // ✅ 新增：About BMI 按钮点击事件
        aboutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("About BMI");
                builder.setMessage("BMI (Body Mass Index) = weight (kg) / [height (m)]²\n\n" +
                        "• <18.5 : Underweight\n" +
                        "• 18.5–22.9 : Normal range\n" +
                        "• 23–24.9 : Overweight\n" +
                        "• ≥25 : Obese");
                builder.setPositiveButton("OK", null);
                builder.show(); // 📘 弹出对话框
            }
        });
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_about) {
            // 弹出BMI介绍对话框
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("About BMI");
            builder.setMessage("BMI = weight (kg) / [height (m)]²");
            builder.setPositiveButton("OK", null);
            builder.show();
            return true;
        } else if (id == R.id.menu_language) {
            Toast.makeText(this, "Language switch feature (demo)", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.clear_result) {
            // 清空结果区域
            TextView resultText = findViewById(R.id.resultText);
            resultText.setText("Result cleared");
            Toast.makeText(this, "Result cleared", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.show_hint) {
            // 提示 BMI 健康范围
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("BMI Health Tips");
            builder.setMessage("A healthy BMI range for adults is 18.5 - 22.9.\nStay active and eat balanced meals!");
            builder.setPositiveButton("Got it", null);
            builder.show();
            return true;
        }

        return super.onContextItemSelected(item);
    }


    private String getBMICategory(int age, double bmi, String gender) {
        if (age > 18) {
            // adult
            if (bmi >= 25) {
                return "Obese";
            } else if (bmi >= 23) {
                return "Overweight";
            } else if (bmi >= 18.5) {
                return "Normal range";
            } else {
                return "Underweight";
            }
        } else if (age >= 6 && age <= 18) {
            // children standard
            double severelyUnderweight, underweight, overweight, severelyOverweight;

            // boys chart
            if (gender.equals("male")) {
                double[][] boysTable = {
                        {6, 12.8, 13.1, 18.9, 21.5},
                        {7, 13.0, 13.3, 19.9, 23.1},
                        {8, 13.2, 13.6, 21.0, 24.7},
                        {9, 13.5, 13.8, 21.9, 26.1},
                        {10, 13.8, 14.1, 22.8, 27.4},
                        {11, 14.1, 14.5, 23.7, 28.4},
                        {12, 14.4, 14.8, 24.4, 29.3},
                        {13, 14.7, 15.1, 25.1, 30.1},
                        {14, 15.0, 15.4, 25.6, 30.7},
                        {15, 15.3, 15.8, 26.2, 31.3},
                        {16, 15.6, 16.1, 26.6, 31.8},
                        {17, 15.9, 16.3, 27.1, 32.2},
                        {18, 16.1, 16.6, 27.5, 32.5}
                };
                int index = age - 6;
                severelyUnderweight = boysTable[index][1];
                underweight = boysTable[index][2];
                overweight = boysTable[index][3];
                severelyOverweight = boysTable[index][4];

                // girls chart
            } else {
                double[][] girlsTable = {
                        {6, 12.6, 12.7, 18.4, 20.6},
                        {7, 12.8, 12.9, 19.2, 21.9},
                        {8, 13.1, 13.2, 20.2, 23.2},
                        {9, 13.4, 13.5, 21.1, 24.5},
                        {10, 13.7, 14.1, 22.0, 25.7},
                        {11, 14.1, 14.4, 22.8, 26.7},
                        {12, 14.4, 14.8, 23.5, 27.6},
                        {13, 14.8, 15.2, 24.1, 28.4},
                        {14, 15.1, 15.5, 24.7, 29.0},
                        {15, 15.4, 15.8, 25.1, 29.5},
                        {16, 15.7, 16.1, 25.5, 29.8},
                        {17, 15.9, 16.3, 25.8, 30.1},
                        {18, 16.1, 16.5, 26.0, 30.4}
                };
                int index = age - 6;
                severelyUnderweight = girlsTable[index][1];
                underweight = girlsTable[index][2];
                overweight = girlsTable[index][3];
                severelyOverweight = girlsTable[index][4];
            }

            // classification
            if (bmi < severelyUnderweight) {
                return "Severely Underweight";
            } else if (bmi < underweight) {
                return "Underweight";
            } else if (bmi < overweight) {
                return "Acceptable Weight";
            } else if (bmi < severelyOverweight) {
                return "Overweight";
            } else {
                return "Severely Overweight";
            }
        } else {
            return "Age out of range (6-18 or >18)";
        }
    }
}