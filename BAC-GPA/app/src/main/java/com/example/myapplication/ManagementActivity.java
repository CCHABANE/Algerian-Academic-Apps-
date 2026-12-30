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

public class ManagementActivity extends AppCompatActivity {

    private TextView tvTotalMarks, tvTotalCoefficients, tvAverage;
    private EditText edtAccounting, edtEconomy, edtMath, edtHistory, edtArabic, edtFrench, edtEnglish, edtPhilosophy, edtIslamic, edtLaw, edtSport, edtAmazigh;
    private TextView tvResultAccounting, tvResultEconomy, tvResultMath, tvResultHistory, tvResultArabic, tvResultFrench, tvResultEnglish, tvResultPhilosophy, tvResultIslamic, tvResultLaw, tvResultSport, tvResultAmazigh;

    private CheckBox chkSport, chkAmazigh;
    private TableRow rowSport, rowAmazigh;

    // معاملات شعبة تسيير واقتصاد الرسمية
    private final int COEFF_ACCOUNTING = 6;
    private final int COEFF_ECONOMY = 5;
    private final int COEFF_MATH = 5;
    private final int COEFF_HISTORY = 4;
    private final int COEFF_ARABIC = 3;
    private final int COEFF_FRENCH = 2;
    private final int COEFF_ENGLISH = 2;
    private final int COEFF_PHILOSOPHY = 2;
    private final int COEFF_ISLAMIC = 2;
    private final int COEFF_LAW = 2;
    private final int COEFF_SPORT = 1;
    private final int COEFF_AMAZIGH = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_management);

        tvTotalMarks = findViewById(R.id.tvTotalMarks);
        tvTotalCoefficients = findViewById(R.id.tvTotalCoefficients);
        tvAverage = findViewById(R.id.tvAverage);

        edtAccounting = findViewById(R.id.edtAccounting);
        tvResultAccounting = findViewById(R.id.tvResultAccounting);

        edtEconomy = findViewById(R.id.edtEconomy);
        tvResultEconomy = findViewById(R.id.tvResultEconomy);

        edtMath = findViewById(R.id.edtMath);
        tvResultMath = findViewById(R.id.tvResultMath);

        edtHistory = findViewById(R.id.edtHistory);
        tvResultHistory = findViewById(R.id.tvResultHistory);

        edtArabic = findViewById(R.id.edtArabic);
        tvResultArabic = findViewById(R.id.tvResultArabic);

        edtFrench = findViewById(R.id.edtFrench);
        tvResultFrench = findViewById(R.id.tvResultFrench);

        edtEnglish = findViewById(R.id.edtEnglish);
        tvResultEnglish = findViewById(R.id.tvResultEnglish);

        edtPhilosophy = findViewById(R.id.edtPhilosophy);
        tvResultPhilosophy = findViewById(R.id.tvResultPhilosophy);

        edtIslamic = findViewById(R.id.edtIslamic);
        tvResultIslamic = findViewById(R.id.tvResultIslamic);

        edtLaw = findViewById(R.id.edtLaw);
        tvResultLaw = findViewById(R.id.tvResultLaw);

        chkSport = findViewById(R.id.chkSport);
        chkAmazigh = findViewById(R.id.chkAmazigh);
        rowSport = findViewById(R.id.rowSport);
        rowAmazigh = findViewById(R.id.rowAmazigh);
        edtSport = findViewById(R.id.edtSport);
        tvResultSport = findViewById(R.id.tvResultSport);
        edtAmazigh = findViewById(R.id.edtAmazigh);
        tvResultAmazigh = findViewById(R.id.tvResultAmazigh);

        setupTextWatcher(edtAccounting);
        setupTextWatcher(edtEconomy);
        setupTextWatcher(edtMath);
        setupTextWatcher(edtHistory);
        setupTextWatcher(edtArabic);
        setupTextWatcher(edtFrench);
        setupTextWatcher(edtEnglish);
        setupTextWatcher(edtPhilosophy);
        setupTextWatcher(edtIslamic);
        setupTextWatcher(edtLaw);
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
        double accounting = getMark(edtAccounting);
        double economy = getMark(edtEconomy);
        double math = getMark(edtMath);
        double history = getMark(edtHistory);
        double arabic = getMark(edtArabic);
        double french = getMark(edtFrench);
        double english = getMark(edtEnglish);
        double philosophy = getMark(edtPhilosophy);
        double islamic = getMark(edtIslamic);
        double law = getMark(edtLaw);

        double resAccounting = accounting * COEFF_ACCOUNTING;
        double resEconomy = economy * COEFF_ECONOMY;
        double resMath = math * COEFF_MATH;
        double resHistory = history * COEFF_HISTORY;
        double resArabic = arabic * COEFF_ARABIC;
        double resFrench = french * COEFF_FRENCH;
        double resEnglish = english * COEFF_ENGLISH;
        double resPhilosophy = philosophy * COEFF_PHILOSOPHY;
        double resIslamic = islamic * COEFF_ISLAMIC;
        double resLaw = law * COEFF_LAW;

        tvResultAccounting.setText(String.format(Locale.US, "%.2f", resAccounting));
        tvResultEconomy.setText(String.format(Locale.US, "%.2f", resEconomy));
        tvResultMath.setText(String.format(Locale.US, "%.2f", resMath));
        tvResultHistory.setText(String.format(Locale.US, "%.2f", resHistory));
        tvResultArabic.setText(String.format(Locale.US, "%.2f", resArabic));
        tvResultFrench.setText(String.format(Locale.US, "%.2f", resFrench));
        tvResultEnglish.setText(String.format(Locale.US, "%.2f", resEnglish));
        tvResultPhilosophy.setText(String.format(Locale.US, "%.2f", resPhilosophy));
        tvResultIslamic.setText(String.format(Locale.US, "%.2f", resIslamic));
        tvResultLaw.setText(String.format(Locale.US, "%.2f", resLaw));

        int totalCoefficients = COEFF_ACCOUNTING + COEFF_ECONOMY + COEFF_MATH + COEFF_HISTORY + COEFF_ARABIC + COEFF_FRENCH + COEFF_ENGLISH + COEFF_PHILOSOPHY + COEFF_ISLAMIC + COEFF_LAW;
        double totalMarks = resAccounting + resEconomy + resMath + resHistory + resArabic + resFrench + resEnglish + resPhilosophy + resIslamic + resLaw;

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
            // تصفير صامت ونظيف بدون أي تنبيهات شكلية معطلة لسرعة الإدخال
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