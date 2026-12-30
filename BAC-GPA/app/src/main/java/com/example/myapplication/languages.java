package com.example.myapplication; // تأكد من مطابقة اسم الـ package الخاص بمشروعك

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class languages extends AppCompatActivity {
    private TextView tvTotalMarks, tvTotalCoefficients, tvAverage;
    private EditText edtLang3, edtArabic, edtFrench, edtEnglish, edtHistory, edtPhilosophy, edtIslamic, edtMath, edtSport, edtAmazigh;
    private TextView tvResultLang3, tvResultArabic, tvResultFrench, tvResultEnglish, tvResultHistory, tvResultPhilosophy, tvResultIslamic, tvResultMath, tvResultSport, tvResultAmazigh;

    private CheckBox chkSport, chkAmazigh;
    private TableRow rowSport, rowAmazigh;

    // معاملات شعبة اللغات الأجنبية الرسمية
    private final int COEFF_LANG3 = 5;
    private final int COEFF_ARABIC = 5;
    private final int COEFF_FRENCH = 4;
    private final int COEFF_ENGLISH = 4;
    private final int COEFF_HISTORY = 2;
    private final int COEFF_PHILOSOPHY = 2;
    private final int COEFF_ISLAMIC = 2;
    private final int COEFF_MATH = 2;
    private final int COEFF_SPORT = 1;
    private final int COEFF_AMAZIGH = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_languages);
        tvTotalMarks = findViewById(R.id.tvTotalMarks);
        tvTotalCoefficients = findViewById(R.id.tvTotalCoefficients);
        tvAverage = findViewById(R.id.tvAverage);

        edtLang3 = findViewById(R.id.edtLang3);
        tvResultLang3 = findViewById(R.id.tvResultLang3);

        edtArabic = findViewById(R.id.edtArabic);
        tvResultArabic = findViewById(R.id.tvResultArabic);

        edtFrench = findViewById(R.id.edtFrench);
        tvResultFrench = findViewById(R.id.tvResultFrench);

        edtEnglish = findViewById(R.id.edtEnglish);
        tvResultEnglish = findViewById(R.id.tvResultEnglish);

        edtHistory = findViewById(R.id.edtHistory);
        tvResultHistory = findViewById(R.id.tvResultHistory);

        edtPhilosophy = findViewById(R.id.edtPhilosophy);
        tvResultPhilosophy = findViewById(R.id.tvResultPhilosophy);

        edtIslamic = findViewById(R.id.edtIslamic);
        tvResultIslamic = findViewById(R.id.tvResultIslamic);

        edtMath = findViewById(R.id.edtMath);
        tvResultMath = findViewById(R.id.tvResultMath);

        chkSport = findViewById(R.id.chkSport);
        chkAmazigh = findViewById(R.id.chkAmazigh);
        rowSport = findViewById(R.id.rowSport);
        rowAmazigh = findViewById(R.id.rowAmazigh);
        edtSport = findViewById(R.id.edtSport);
        tvResultSport = findViewById(R.id.tvResultSport);
        edtAmazigh = findViewById(R.id.edtAmazigh);
        tvResultAmazigh = findViewById(R.id.tvResultAmazigh);

        setupTextWatcher(edtLang3);
        setupTextWatcher(edtArabic);
        setupTextWatcher(edtFrench);
        setupTextWatcher(edtEnglish);
        setupTextWatcher(edtHistory);
        setupTextWatcher(edtPhilosophy);
        setupTextWatcher(edtIslamic);
        setupTextWatcher(edtMath);
        setupTextWatcher(edtSport);
        setupTextWatcher(edtAmazigh);

        chkSport.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    rowSport.setVisibility(View.VISIBLE);
                } else {
                    rowSport.setVisibility(View.GONE);
                    edtSport.setText("");
                }
                calculateResult();
            }
        });

        chkAmazigh.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    rowAmazigh.setVisibility(View.VISIBLE);
                } else {
                    rowAmazigh.setVisibility(View.GONE);
                    edtAmazigh.setText("");
                }
                calculateResult();
            }
        });

        calculateResult();
    }

    private void setupTextWatcher(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calculateResult();
            }
        });
    }

    private void calculateResult() {
        double lang3 = getMark(edtLang3);
        double arabic = getMark(edtArabic);
        double french = getMark(edtFrench);
        double english = getMark(edtEnglish);
        double history = getMark(edtHistory);
        double philosophy = getMark(edtPhilosophy);
        double islamic = getMark(edtIslamic);
        double math = getMark(edtMath);

        double resLang3 = lang3 * COEFF_LANG3;
        double resArabic = arabic * COEFF_ARABIC;
        double resFrench = french * COEFF_FRENCH;
        double resEnglish = english * COEFF_ENGLISH;
        double resHistory = history * COEFF_HISTORY;
        double resPhilosophy = philosophy * COEFF_PHILOSOPHY;
        double resIslamic = islamic * COEFF_ISLAMIC;
        double resMath = math * COEFF_MATH;

        tvResultLang3.setText(String.format(Locale.US, "%.2f", resLang3));
        tvResultArabic.setText(String.format(Locale.US, "%.2f", resArabic));
        tvResultFrench.setText(String.format(Locale.US, "%.2f", resFrench));
        tvResultEnglish.setText(String.format(Locale.US, "%.2f", resEnglish));
        tvResultHistory.setText(String.format(Locale.US, "%.2f", resHistory));
        tvResultPhilosophy.setText(String.format(Locale.US, "%.2f", resPhilosophy));
        tvResultIslamic.setText(String.format(Locale.US, "%.2f", resIslamic));
        tvResultMath.setText(String.format(Locale.US, "%.2f", resMath));

        int totalCoefficients = COEFF_LANG3 + COEFF_ARABIC + COEFF_FRENCH + COEFF_ENGLISH + COEFF_HISTORY + COEFF_PHILOSOPHY + COEFF_ISLAMIC + COEFF_MATH;
        double totalMarks = resLang3 + resArabic + resFrench + resEnglish + resHistory + resPhilosophy + resIslamic + resMath;

        if (chkSport.isChecked()) {
            double sport = getMark(edtSport);
            double resSport = sport * COEFF_SPORT;
            tvResultSport.setText(String.format(Locale.US, "%.2f", resSport));
            totalMarks += resSport;
            totalCoefficients += COEFF_SPORT;
        } else {
            tvResultSport.setText("0.00");
        }

        if (chkAmazigh.isChecked()) {
            double amazigh = getMark(edtAmazigh);
            double resAmazigh = amazigh * COEFF_AMAZIGH;
            tvResultAmazigh.setText(String.format(Locale.US, "%.2f", resAmazigh));
            totalMarks += resAmazigh;
            totalCoefficients += COEFF_AMAZIGH;
        } else {
            tvResultAmazigh.setText("0.00");
        }

        double average = totalCoefficients > 0 ? totalMarks / totalCoefficients : 0.0;

        tvTotalMarks.setText(String.format(Locale.US, "%.2f", totalMarks));
        tvTotalCoefficients.setText(String.valueOf(totalCoefficients));
        tvAverage.setText(String.format(Locale.US, "%.2f", average));
    }

    private double getMark(EditText editText) {
        String text = editText.getText().toString().trim();
        if (text.isEmpty()) {
            return 0.0;
        }
        try {
            double mark = Double.parseDouble(text);
            if (mark > 20.0) {
                editText.setText("");
                return 0.0;
            }
            return mark;
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}