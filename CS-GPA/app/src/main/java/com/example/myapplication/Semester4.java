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

public class Semester4 extends AppCompatActivity {

    // 1. Declare class fields (S4 Modules)
    private TextInputEditText se1Exam, se1TD, se1TP;
    private TextInputEditText tlExam, tlTD;
    private TextInputEditText bddExam, bddTD, bddTP;
    private TextInputEditText poo2Exam, poo2TP;
    private TextInputEditText plExam, plTD;
    private TextInputEditText prob2Exam, prob2TD;
    private TextInputEditText entreExam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_semester4);

        // 2. Initialize Views inside onCreate AFTER setContentView
        se1Exam = findViewById(R.id.SE1EXAM);
        se1TD = findViewById(R.id.SE1TD);
        se1TP = findViewById(R.id.SE1TP);

        tlExam = findViewById(R.id.TLEXAM);
        tlTD = findViewById(R.id.TLTD);

        bddExam = findViewById(R.id.BDDEXAM);
        bddTD = findViewById(R.id.BDDTD);
        bddTP = findViewById(R.id.BDDTP);

        poo2Exam = findViewById(R.id.POO2EXAM);
        poo2TP = findViewById(R.id.POO2TP);

        plExam = findViewById(R.id.PLEXAM);
        plTD = findViewById(R.id.PLTD);

        prob2Exam = findViewById(R.id.PROB2EXAM);
        prob2TD = findViewById(R.id.PROB2TD);

        entreExam = findViewById(R.id.ENTREEXAM);

        EditText[] allInputs = {
                se1Exam, se1TD, se1TP,
                tlExam, tlTD,
                bddExam, bddTD, bddTP,
                poo2Exam, poo2TP,
                plExam, plTD,
                prob2Exam, prob2TD,
                entreExam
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

        // --- 1. Système d'exploitation 1 (Coef: 4 | Credit: 5) [Exam: 60%, TD: 20%, TP: 20%] ---
        double se1Ex = parseNote(se1Exam);
        double se1TdVal = parseNote(se1TD);
        double se1TpVal = parseNote(se1TP);
        double se1Note = 0.6 * se1Ex + 0.2 * se1TdVal + 0.2 * se1TpVal;
        totalPoints += se1Note * 4;
        if (se1Note >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 2. Théorie des langages (Coef: 3 | Credit: 5) [Exam: 60%, TD: 40%] ---
        double tlEx = parseNote(tlExam);
        double tlTdVal = parseNote(tlTD);
        double tlNote = 0.6 * tlEx + 0.4 * tlTdVal;
        totalPoints += tlNote * 3;
        if (tlNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 3. Base de données (Coef: 3 | Credit: 5) [Exam: 60%, TD: 20%, TP: 20%] ---
        double bddEx = parseNote(bddExam);
        double bddTdVal = parseNote(bddTD);
        double bddTpVal = parseNote(bddTP);
        double bddNote = 0.6 * bddEx + 0.2 * bddTdVal + 0.2 * bddTpVal;
        totalPoints += bddNote * 3;
        if (bddNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 4. Programmation orientée objet 2 (Coef: 4 | Credit: 5) [Exam: 60%, TP: 40%] ---
        double poo2Ex = parseNote(poo2Exam);
        double poo2TpVal = parseNote(poo2TP);
        double poo2Note = 0.6 * poo2Ex + 0.4 * poo2TpVal;
        totalPoints += poo2Note * 4;
        if (poo2Note >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 5. Programmation Linéaire (Coef: 2 | Credit: 4) [Exam: 60%, TD: 40%] ---
        double plEx = parseNote(plExam);
        double plTdVal = parseNote(plTD);
        double plNote = 0.6 * plEx + 0.4 * plTdVal;
        totalPoints += plNote * 2;
        if (plNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 4));
        }

        // --- 6. Probabilités et Statistique 2 (Coef: 2 | Credit: 4) [Exam: 60%, TD: 40%] ---
        double prob2Ex = parseNote(prob2Exam);
        double prob2TdVal = parseNote(prob2TD);
        double prob2Note = 0.6 * prob2Ex + 0.4 * prob2TdVal;
        totalPoints += prob2Note * 2;
        if (prob2Note >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 4));
        }

        // --- 7. Entreprenariat (Coef: 1 | Credit: 2) [Exam: 100%] ---
        double entreNote = parseNote(entreExam);
        totalPoints += entreNote * 1;
        if (entreNote >= 10) {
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