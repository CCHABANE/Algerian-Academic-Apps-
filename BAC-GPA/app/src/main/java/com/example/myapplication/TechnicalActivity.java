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

public class TechnicalActivity extends AppCompatActivity {
    private TextView tvTotalMarks, tvTotalCoefficients, tvAverage;
    private EditText edtMath, edtPhysics, edtTech, edtArabic, edtFrench, edtEnglish, edtPhilosophy, edtHistory, edtIslamic, edtSport, edtAmazigh;
    private TextView tvResultMath, tvResultPhysics, tvResultTech, tvResultArabic, tvResultFrench, tvResultEnglish, tvResultPhilosophy, tvResultHistory, tvResultIslamic, tvResultSport, tvResultAmazigh;
    private CheckBox chkSport, chkAmazigh;
    private TableRow rowSport, rowAmazigh;
    // المعاملات الرسمية والمصححة لشعبة تقني رياضي
    private final int COEFF_MATH = 6;
    private final int COEFF_PHYSICS = 5;
    private final int COEFF_TECH = 7; // تم التعديل إلى 7 بنجاح
    private final int COEFF_ARABIC = 3;
    private final int COEFF_FRENCH = 2;
    private final int COEFF_ENGLISH = 2;
    private final int COEFF_PHILOSOPHY = 2;
    private final int COEFF_HISTORY = 2;
    private final int COEFF_ISLAMIC = 2;
    private final int COEFF_SPORT = 1;
    private final int COEFF_AMAZIGH = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technical);
        // ربط عناصر الواجهة العليا
        tvTotalMarks = findViewById(R.id.tvTotalMarks);
        tvTotalCoefficients = findViewById(R.id.tvTotalCoefficients);
        tvAverage = findViewById(R.id.tvAverage);
        // ربط حقول الإدخال ومجاميع المواد
        edtMath = findViewById(R.id.edtMath);
        tvResultMath = findViewById(R.id.tvResultMath);
        edtPhysics = findViewById(R.id.edtPhysics);
        tvResultPhysics = findViewById(R.id.tvResultPhysics);
        edtTech = findViewById(R.id.edtTech);
        tvResultTech = findViewById(R.id.tvResultTech);
        edtArabic = findViewById(R.id.edtArabic);
        tvResultArabic = findViewById(R.id.tvResultArabic);
        edtFrench = findViewById(R.id.edtFrench);
        tvResultFrench = findViewById(R.id.tvResultFrench);
        edtEnglish = findViewById(R.id.edtEnglish);
        tvResultEnglish = findViewById(R.id.tvResultEnglish);
        edtPhilosophy = findViewById(R.id.edtPhilosophy);
        tvResultPhilosophy = findViewById(R.id.tvResultPhilosophy);

        edtHistory = findViewById(R.id.edtHistory);
        tvResultHistory = findViewById(R.id.tvResultHistory);

        edtIslamic = findViewById(R.id.edtIslamic);
        tvResultIslamic = findViewById(R.id.tvResultIslamic);

        // ربط المواد الاختيارية
        chkSport = findViewById(R.id.chkSport);
        chkAmazigh = findViewById(R.id.chkAmazigh);
        rowSport = findViewById(R.id.rowSport);
        rowAmazigh = findViewById(R.id.rowAmazigh);
        edtSport = findViewById(R.id.edtSport);
        tvResultSport = findViewById(R.id.tvResultSport);
        edtAmazigh = findViewById(R.id.edtAmazigh);
        tvResultAmazigh = findViewById(R.id.tvResultAmazigh);

        // تفعيل المستمعات الذكية لجميع الحقول
        setupTextWatcher(edtMath);
        setupTextWatcher(edtPhysics);
        setupTextWatcher(edtTech);
        setupTextWatcher(edtArabic);
        setupTextWatcher(edtFrench);
        setupTextWatcher(edtEnglish);
        setupTextWatcher(edtPhilosophy);
        setupTextWatcher(edtHistory);
        setupTextWatcher(edtIslamic);
        setupTextWatcher(edtSport);
        setupTextWatcher(edtAmazigh);

        // إدارة ظهور واختفاء المواد الاختيارية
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
        double math = getMark(edtMath);
        double physics = getMark(edtPhysics);
        double tech = getMark(edtTech);
        double arabic = getMark(edtArabic);
        double french = getMark(edtFrench);
        double english = getMark(edtEnglish);
        double philosophy = getMark(edtPhilosophy);
        double history = getMark(edtHistory);
        double islamic = getMark(edtIslamic);

        double resMath = math * COEFF_MATH;
        double resPhysics = physics * COEFF_PHYSICS;
        double resTech = tech * COEFF_TECH;
        double resArabic = arabic * COEFF_ARABIC;
        double resFrench = french * COEFF_FRENCH;
        double resEnglish = english * COEFF_ENGLISH;
        double resPhilosophy = philosophy * COEFF_PHILOSOPHY;
        double resHistory = history * COEFF_HISTORY;
        double resIslamic = islamic * COEFF_ISLAMIC;

        tvResultMath.setText(String.format(Locale.US, "%.2f", resMath));
        tvResultPhysics.setText(String.format(Locale.US, "%.2f", resPhysics));
        tvResultTech.setText(String.format(Locale.US, "%.2f", resTech));
        tvResultArabic.setText(String.format(Locale.US, "%.2f", resArabic));
        tvResultFrench.setText(String.format(Locale.US, "%.2f", resFrench));
        tvResultEnglish.setText(String.format(Locale.US, "%.2f", resEnglish));
        tvResultPhilosophy.setText(String.format(Locale.US, "%.2f", resPhilosophy));
        tvResultHistory.setText(String.format(Locale.US, "%.2f", resHistory));
        tvResultIslamic.setText(String.format(Locale.US, "%.2f", resIslamic));

        int totalCoefficients = COEFF_MATH + COEFF_PHYSICS + COEFF_TECH + COEFF_ARABIC + COEFF_FRENCH + COEFF_ENGLISH + COEFF_PHILOSOPHY + COEFF_HISTORY + COEFF_ISLAMIC;
        double totalMarks = resMath + resPhysics + resTech + resArabic + resFrench + resEnglish + resPhilosophy + resHistory + resIslamic;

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