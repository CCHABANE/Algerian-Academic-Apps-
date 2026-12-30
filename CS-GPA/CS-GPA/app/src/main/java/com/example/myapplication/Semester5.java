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

public class Semester5 extends AppCompatActivity {

    // 1. Declare class fields (S5 Modules)
    private TextInputEditText resExam, resTD, resTP;
    private TextInputEditText compExam, compTD, compTP;
    private TextInputEditText glExam, glTD;
    private TextInputEditText webExam, webTP;
    private TextInputEditText opsExam, opsTP;
    private TextInputEditText tgExam, tgTD;
    private TextInputEditText redExam, redTP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_semester5);

        // 2. Initialize Views inside onCreate AFTER setContentView
        resExam = findViewById(R.id.RESEXAM);
        resTD = findViewById(R.id.RESTD);
        resTP = findViewById(R.id.RESTP);

        compExam = findViewById(R.id.COMPEXAM);
        compTD = findViewById(R.id.COMPTD);
        compTP = findViewById(R.id.COMPTP);

        glExam = findViewById(R.id.GLEXAM);
        glTD = findViewById(R.id.GLTD);

        webExam = findViewById(R.id.WEBEXAM);
        webTP = findViewById(R.id.WEBTP);

        opsExam = findViewById(R.id.OPSEXAM);
        opsTP = findViewById(R.id.OPSTP);

        tgExam = findViewById(R.id.TGEXAM);
        tgTD = findViewById(R.id.TGTD);

        redExam = findViewById(R.id.REDEXAM);
        redTP = findViewById(R.id.REDTP);

        EditText[] allInputs = {
                resExam, resTD, resTP,
                compExam, compTD, compTP,
                glExam, glTD,
                webExam, webTP,
                opsExam, opsTP,
                tgExam, tgTD,
                redExam, redTP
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

        // --- 1. Réseaux (Coef: 4 | Credit: 5) [Exam: 60%, TD: 20%, TP: 20%] ---
        double resEx = parseNote(resExam);
        double resTdVal = parseNote(resTD);
        double resTpVal = parseNote(resTP);
        double resNote = 0.6 * resEx + 0.2 * resTdVal + 0.2 * resTpVal;
        totalPoints += resNote * 4;
        if (resNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 2. Compilation (Coef: 3 | Credit: 5) [Exam: 60%, TD: 20%, TP: 20%] ---
        double compEx = parseNote(compExam);
        double compTdVal = parseNote(compTD);
        double compTpVal = parseNote(compTP);
        double compNote = 0.6 * compEx + 0.2 * compTdVal + 0.2 * compTpVal;
        totalPoints += compNote * 3;
        if (compNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 3. Génie Logiciel (Coef: 3 | Credit: 5) [Exam: 60%, TD: 40%] ---
        double glEx = parseNote(glExam);
        double glTdVal = parseNote(glTD);
        double glNote = 0.6 * glEx + 0.4 * glTdVal;
        totalPoints += glNote * 3;
        if (glNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 4. Développement d'Applications Web (Coef: 3 | Credit: 5) [Exam: 60%, TP: 40%] ---
        double webEx = parseNote(webExam);
        double webTpVal = parseNote(webTP);
        double webNote = 0.6 * webEx + 0.4 * webTpVal;
        totalPoints += webNote * 3;
        if (webNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 5));
        }

        // --- 5. Outils de programmation scientifique (Coef: 2 | Credit: 4) [Exam: 60%, TP: 40%] ---
        double opsEx = parseNote(opsExam);
        double opsTpVal = parseNote(opsTP);
        double opsNote = 0.6 * opsEx + 0.4 * opsTpVal;
        totalPoints += opsNote * 2;
        if (opsNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 4));
        }

        // --- 6. Théorie des graphes (Coef: 2 | Credit: 4) [Exam: 60%, TD: 40%] ---
        double tgEx = parseNote(tgExam);
        double tgTdVal = parseNote(tgTD);
        double tgNote = 0.6 * tgEx + 0.4 * tgTdVal;
        totalPoints += tgNote * 2;
        if (tgNote >= 10) {
            double currentCredit = Double.parseDouble(creditResult.getText().toString());
            creditResult.setText(String.valueOf((int) currentCredit + 4));
        }

        // --- 7. Rédaction Scientifique (Coef: 1 | Credit: 2) [Exam: 60%, TP: 40%] ---
        double redEx = parseNote(redExam);
        double redTpVal = parseNote(redTP);
        double redNote = 0.6 * redEx + 0.4 * redTpVal;
        totalPoints += redNote * 1;
        if (redNote >= 10) {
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