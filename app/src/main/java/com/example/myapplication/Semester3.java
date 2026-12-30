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

    public class Semester3 extends AppCompatActivity {

        // 1. Declare class fields (NO findViewById here)
        private TextInputEditText archExam, archTD, archTP;
        private TextInputEditText asd3Exam, asd3TD, asd3TP;
        private TextInputEditText siExam, siTD;
        private TextInputEditText pooExam, pooTP;
        private TextInputEditText mnExam, mnTP;
        private TextInputEditText probExam, probTD;
        private TextInputEditText projetExam, projetTP;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.activity_semester3);

            // 2. Initialize Views inside onCreate AFTER setContentView
            archExam = findViewById(R.id.ARCHEXAM);
            archTD = findViewById(R.id.ARCHTD);
            archTP = findViewById(R.id.ARCHTP);

            asd3Exam = findViewById(R.id.ASD3EXAM);
            asd3TD = findViewById(R.id.ASD3TD);
            asd3TP = findViewById(R.id.ASD3TP);

            siExam = findViewById(R.id.SIEXAM);
            siTD = findViewById(R.id.SITD);

            pooExam = findViewById(R.id.POOEXAM);
            pooTP = findViewById(R.id.POOTP);

            mnExam = findViewById(R.id.MNEXAM);
            mnTP = findViewById(R.id.MNTP);

            probExam = findViewById(R.id.PROBEXAM);
            probTD = findViewById(R.id.PROBTD);

            projetExam = findViewById(R.id.PROJETEXAM);
            projetTP = findViewById(R.id.PROJETTP);

            EditText[] allInputs = {
                    asd3Exam, asd3TD, asd3TP,
                    archExam, archTD, archTP,
                    siTD, siExam, pooExam, pooTP,
                    mnTP, mnExam, probExam, probTD, projetExam, projetTP
            };

            // 3. Attach validation and real-time computation
            for (EditText input : allInputs) {
    //            if (input != null) {
                    setupMaxScoreAndRealtime(input);
    //            }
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

        private double calcModuleAvg(double exam, double td, double tp, boolean hasTd, boolean hasTp) {
            if (hasTd && hasTp) {
                double tdTpAvg = (td + tp) / 2.0;
                return (exam * 0.6) + (tdTpAvg * 0.4);
            } else if (hasTd) {
                return (exam * 0.6) + (td * 0.4);
            } else if (hasTp) {
                return (exam * 0.6) + (tp * 0.4);
            } else {
                return exam;
            }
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
            // ==================== [ 1. Validation (> 20 Check) ] ====================

            // --- Architecture des ordinateurs ---
            String archExamText = archExam.getText().toString().trim();
            if (!archExamText.isEmpty() && Double.parseDouble(archExamText) > 20) {
                archExam.setText("");
                return;
            }
            String archTdText = archTD.getText().toString().trim();
            if (!archTdText.isEmpty() && Double.parseDouble(archTdText) > 20) {
                archTD.setText("");
                return;
            }
            String archTpText = archTP.getText().toString().trim();
            if (!archTpText.isEmpty() && Double.parseDouble(archTpText) > 20) {
                archTP.setText("");
                return;
            }

            // --- Algorithmique et structure de données 3 (ASD3) ---
            String asd3ExamText = asd3Exam.getText().toString().trim();
            if (!asd3ExamText.isEmpty() && Double.parseDouble(asd3ExamText) > 20) {
                asd3Exam.setText("");
                return;
            }
            String asd3TdText = asd3TD.getText().toString().trim();
            if (!asd3TdText.isEmpty() && Double.parseDouble(asd3TdText) > 20) {
                asd3TD.setText("");
                return;
            }
            String asd3TpText = asd3TP.getText().toString().trim();
            if (!asd3TpText.isEmpty() && Double.parseDouble(asd3TpText) > 20) {
                asd3TP.setText("");
                return;
            }

            // --- Systèmes d'information ---
            String siExamText = siExam.getText().toString().trim();
            if (!siExamText.isEmpty() && Double.parseDouble(siExamText) > 20) {
                siExam.setText("");
                return;
            }
            String siTdText = siTD.getText().toString().trim();
            if (!siTdText.isEmpty() && Double.parseDouble(siTdText) > 20) {
                siTD.setText("");
                return;
            }

            // --- Programmation orientée objet 1 (POO 1) ---
            String pooExamText = pooExam.getText().toString().trim();
            if (!pooExamText.isEmpty() && Double.parseDouble(pooExamText) > 20) {
                pooExam.setText("");
                return;
            }
            String pooTpText = pooTP.getText().toString().trim();
            if (!pooTpText.isEmpty() && Double.parseDouble(pooTpText) > 20) {
                pooTP.setText("");
                return;
            }

            // --- Méthodes Numériques ---
            String mnExamText = mnExam.getText().toString().trim();
            if (!mnExamText.isEmpty() && Double.parseDouble(mnExamText) > 20) {
                mnExam.setText("");
                return;
            }
            String mnTpText = mnTP.getText().toString().trim();
            if (!mnTpText.isEmpty() && Double.parseDouble(mnTpText) > 20) {
                mnTP.setText("");
                return;
            }

            // --- Probabilités et statistique 1 ---
            String probExamText = probExam.getText().toString().trim();
            if (!probExamText.isEmpty() && Double.parseDouble(probExamText) > 20) {
                probExam.setText("");
                return;
            }
            String probTdText = probTD.getText().toString().trim();
            if (!probTdText.isEmpty() && Double.parseDouble(probTdText) > 20) {
                probTD.setText("");
                return;
            }

            // --- Gestion de projets ---
            String projetExamText = projetExam.getText().toString().trim();
            if (!projetExamText.isEmpty() && Double.parseDouble(projetExamText) > 20) {
                projetExam.setText("");
                return;
            }
            String projetTpText = projetTP.getText().toString().trim();
            if (!projetTpText.isEmpty() && Double.parseDouble(projetTpText) > 20) {
                projetTP.setText("");
                return;
            }

            // ==================== [ 2. GPA & Credit Calculation ] ====================

            TextView creditResult = findViewById(R.id.creditresult);
            TextView gpaResult = findViewById(R.id.GPAresult);

            if (creditResult == null || gpaResult == null) return;

            creditResult.setText("0");
            double totalPoints = 0;

            // --- 1. Architecture des ordinateurs (Coef: 3 | Credit: 5) [Exam, TD, TP] ---
            double archEx = parseNote(archExam);
            double archTdVal = parseNote(archTD);
            double archTpVal = parseNote(archTP);
            double archNote = 0.6 * archEx + 0.2 * archTdVal + 0.2 * archTpVal;
            totalPoints += archNote * 3;
            if (archNote >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 5));
            }

            // --- 2. Algorithmique et structure de données 3 (Coef: 4 | Credit: 6) [Exam, TD, TP] ---
            double asd3Ex = parseNote(asd3Exam);
            double asd3TdVal = parseNote(asd3TD);
            double asd3TpVal = parseNote(asd3TP);
            double asd3Note = 0.6 * asd3Ex + 0.2 * asd3TdVal + 0.2 * asd3TpVal;
            totalPoints += asd3Note * 4;
            if (asd3Note >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 6));
            }

            // --- 3. Systèmes d'information (Coef: 2 | Credit: 4) [Exam, TD] ---
            double siEx = parseNote(siExam);
            double siTdVal = parseNote(siTD);
            double siNote = 0.6 * siEx + 0.4 * siTdVal;
            totalPoints += siNote * 2;
            if (siNote >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 4));
            }

            // --- 4. Programmation orientée objet 1 (Coef: 4 | Credit: 5) [Exam, TP] ---
            double pooEx = parseNote(pooExam);
            double pooTpVal = parseNote(pooTP);
            double pooNote = 0.6 * pooEx + 0.4 * pooTpVal;
            totalPoints += pooNote * 4;
            if (pooNote >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 5));
            }

            // --- 5. Méthodes Numériques (Coef: 2 | Credit: 4) [Exam, TP] ---
            double mnEx = parseNote(mnExam);
            double mnTpVal = parseNote(mnTP);
            double mnNote = 0.6 * mnEx + 0.4 * mnTpVal;
            totalPoints += mnNote * 2;
            if (mnNote >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 4));
            }

            // --- 6. Probabilités et statistique 1 (Coef: 2 | Credit: 4) [Exam, TD] ---
            double probEx = parseNote(probExam);
            double probTdVal = parseNote(probTD);
            double probNote = 0.6 * probEx + 0.4 * probTdVal;
            totalPoints += probNote * 2;
            if (probNote >= 10) {
                double currentCredit = Double.parseDouble(creditResult.getText().toString());
                creditResult.setText(String.valueOf((int) currentCredit + 4));
            }

            // --- 7. Gestion de projets (Coef: 1 | Credit: 2) [Exam, TP] ---
            double projetEx = parseNote(projetExam);
            double projetTpVal = parseNote(projetTP);
            double projetNote = 0.6 * projetEx + 0.4 * projetTpVal;
            totalPoints += projetNote * 1;
            if (projetNote >= 10) {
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