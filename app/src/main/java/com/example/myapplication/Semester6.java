package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class Semester6 extends AppCompatActivity {

    // 1. Declare class fields (S6 Modules)
    private TextInputEditText se2Exam, se2TD, se2TP;
    private TextInputEditText secExam, secTP;
    private TextInputEditText riExam, riTD;
    private TextInputEditText iaExam, iaTP;
    private TextInputEditText projetExam;
    private TextInputEditText imExam;
    private TextInputEditText deoExam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_semester6);

        // 2. Initialize Views inside onCreate AFTER setContentView
        se2Exam = findViewById(R.id.SE2EXAM);
        se2TD = findViewById(R.id.SE2TD);
        se2TP = findViewById(R.id.SE2TP);

        secExam = findViewById(R.id.SECEXAM);
        secTP = findViewById(R.id.SECTP);

        riExam = findViewById(R.id.RIEXAM);
        riTD = findViewById(R.id.RITD);

        iaExam = findViewById(R.id.IAEXAM);
        iaTP = findViewById(R.id.IATP);

        projetExam = findViewById(R.id.PROJETEXAM);
        imExam = findViewById(R.id.IMEXAM);
        deoExam = findViewById(R.id.DEOEXAM);

        EditText[] allInputs = {
                se2Exam, se2TD, se2TP,
                secExam, secTP,
                riExam, riTD,
                iaExam, iaTP,
                projetExam, imExam, deoExam
        };

        // 3. Attach validation and real-time computation
        for (EditText input : allInputs) {
            if (input != null) {
                setupMaxScoreAndRealtime(input);
            }
        }
    }

    void setupMaxScoreAndRealtime(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString().trim();
                if (!input.isEmpty()) {
                    try {
                        double value = Double.parseDouble(input);
                        if (value > 20) {
                            editText.setText(""); // Clear invalid input
                            return;
                        }
                    } catch (NumberFormatException ignored) {}
                }
                calculateEverything(); // Triggers calculation on text change
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });
    }

    private double parseNote(EditText editText) {
        if (editText == null) return 0.0;
        String value = editText.getText().toString().trim();
        if (value.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private void calculateEverything() {
        TextView creditResult = findViewById(R.id.creditresult);
        TextView gpaResult = findViewById(R.id.GPAresult);

        if (creditResult == null || gpaResult == null) return;

        creditResult.setText("0");
        double totalPoints = 0;

        // --- 1. Système d'exploitation 2 (Coef: 3 | Credit: 5) [Exam: 60%, TD: 20%, TP: 20%] ---
        double se2Ex = parseNote(se2Exam);
        double se2TdVal = parseNote(se2TD);
        double se2TpVal = parseNote(se2TP);
        double se2Note = 0.6 * se2Ex + 0.2 * se2TdVal + 0.2 * se2TpVal;
        totalPoints += se2Note * 3;
        if (se2Note >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 2. Sécurité Informatique (Coef: 3 | Credit: 5) [Exam: 60%, TP: 40%] ---
        double secEx = parseNote(secExam);
        double secTpVal = parseNote(secTP);
        double secNote = 0.6 * secEx + 0.4 * secTpVal;
        totalPoints += secNote * 3;
        if (secNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 3. Recherche d'information (Coef: 3 | Credit: 5) [Exam: 60%, TD: 40%] ---
        double riEx = parseNote(riExam);
        double riTdVal = parseNote(riTD);
        double riNote = 0.6 * riEx + 0.4 * riTdVal;
        totalPoints += riNote * 3;
        if (riNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 4. Fondements de l'IA (Coef: 3 | Credit: 5) [Exam: 60%, TP: 40%] ---
        double iaEx = parseNote(iaExam);
        double iaTpVal = parseNote(iaTP);
        double iaNote = 0.6 * iaEx + 0.4 * iaTpVal;
        totalPoints += iaNote * 3;
        if (iaNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 5. Projet (Coef: 4 | Credit: 6) [Exam: 100%] ---
        double projetNote = parseNote(projetExam);
        totalPoints += projetNote * 4;
        if (projetNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 6));
        }

        // --- 6. Intelligence métier (Coef: 1 | Credit: 2) [Exam: 100%] ---
        double imNote = parseNote(imExam);
        totalPoints += imNote * 1;
        if (imNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 2));
        }

        // --- 7. Déontologie de l'informatique (Coef: 1 | Credit: 2) [Exam: 100%] ---
        double deoNote = parseNote(deoExam);
        totalPoints += deoNote * 1;
        if (deoNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 2));
        }

        // --- Final GPA calculation & LMD full credit check (30 credits if overall GPA >= 10) ---
        double gpa = totalPoints / 18.0;
        if (gpa >= 10.0) {
            creditResult.setText("30");
        }
        gpaResult.setText(String.format(Locale.US, "%.2f", gpa));
    }
}