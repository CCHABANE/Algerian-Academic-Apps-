package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculationActivity extends AppCompatActivity {

    private TextView tvTotalMarks, tvTotalCoefficients, tvAverage;
    private EditText[] editTexts;
    private TextView[] resultViews;

    private final double[] coefficients = {6.0, 5.0, 5.0, 3.0, 2.0, 2.0, 2.0, 2.0, 2.0, 1.0, 2.0};
    private final boolean[] isRowVisible = {true, true, true, true, true, true, true, true, true, false, false};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculation);

        tvTotalMarks = findViewById(R.id.tvTotalMarks);
        tvTotalCoefficients = findViewById(R.id.tvTotalCoefficients);
        tvAverage = findViewById(R.id.tvAverage);

        editTexts = new EditText[]{
                findViewById(R.id.edtScience), findViewById(R.id.edtMath), findViewById(R.id.edtPhysics),
                findViewById(R.id.edtArabic), findViewById(R.id.edtFrench), findViewById(R.id.edtEnglish),
                findViewById(R.id.edtPhilosophy), findViewById(R.id.edtHistory), findViewById(R.id.edtIslamic),
                findViewById(R.id.edtSport), findViewById(R.id.edtAmazigh)
        };

        resultViews = new TextView[]{
                findViewById(R.id.tvResultScience), findViewById(R.id.tvResultMath), findViewById(R.id.tvResultPhysics),
                findViewById(R.id.tvResultArabic), findViewById(R.id.tvResultFrench), findViewById(R.id.tvResultEnglish),
                findViewById(R.id.tvResultPhilosophy), findViewById(R.id.tvResultHistory), findViewById(R.id.tvResultIslamic),
                findViewById(R.id.tvResultSport), findViewById(R.id.tvResultAmazigh)
        };

        TableRow rowSport = findViewById(R.id.rowSport);
        TableRow rowAmazigh = findViewById(R.id.rowAmazigh);
        CheckBox chkSport = findViewById(R.id.chkSport);
        CheckBox chkAmazigh = findViewById(R.id.chkAmazigh);

        if (chkSport != null) {
            chkSport.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (rowSport != null) rowSport.setVisibility(isChecked ? View.VISIBLE : View.GONE);
                isRowVisible[9] = isChecked;
                if (!isChecked && editTexts[9] != null) editTexts[9].setText("");
                calculateTotalAverage();
            });
        }

        if (chkAmazigh != null) {
            chkAmazigh.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (rowAmazigh != null) rowAmazigh.setVisibility(isChecked ? View.VISIBLE : View.GONE);
                isRowVisible[10] = isChecked;
                if (!isChecked && editTexts[10] != null) editTexts[10].setText("");
                calculateTotalAverage();
            });
        }

        for (int i = 0; i < editTexts.length; i++) {
            final int index = i;
            if (editTexts[i] == null) continue;

            editTexts[i].addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable s) {
                    String input = s.toString();
                    if (!input.isEmpty()) {
                        try {
                            double score = Double.parseDouble(input);
                            if (score > 20) {
                                editTexts[index].setText("");
                                if (resultViews[index] != null) resultViews[index].setText("0.00");
                                calculateTotalAverage();
                                return;
                            }
                            double subjectTotal = score * coefficients[index];
                            if (resultViews[index] != null) {
                                resultViews[index].setText(String.format("%.2f", subjectTotal));
                            }
                        } catch (NumberFormatException e) {
                            if (resultViews[index] != null) resultViews[index].setText("0.00");
                        }
                    } else {
                        if (resultViews[index] != null) resultViews[index].setText("0.00");
                    }
                    calculateTotalAverage();
                }
            });
        }

        calculateTotalAverage();

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }

    private void calculateTotalAverage() {
        double totalMarksSum = 0.0;
        double totalCoefficientsSum = 0.0;

        for (int i = 0; i < editTexts.length; i++) {
            if (editTexts[i] == null || !isRowVisible[i]) continue;

            String input = editTexts[i].getText().toString();
            double score = input.isEmpty() ? 0.0 : Double.parseDouble(input);

            totalMarksSum += (score * coefficients[i]);
            totalCoefficientsSum += coefficients[i];
        }

        if (tvTotalMarks != null) tvTotalMarks.setText(String.format("%.2f", totalMarksSum));
        if (tvTotalCoefficients != null) tvTotalCoefficients.setText(String.format("%.0f", totalCoefficientsSum));

        if (tvAverage != null) {
            if (totalCoefficientsSum > 0) {
                double avg = totalMarksSum / totalCoefficientsSum;
                tvAverage.setText(String.format("%.2f", avg));
            } else {
                tvAverage.setText("0.00");
            }
        }
    }
}