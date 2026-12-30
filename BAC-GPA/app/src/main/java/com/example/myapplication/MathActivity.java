package com.example.myapplication;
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
public class MathActivity extends AppCompatActivity {
    // تعريف عناصر الواجهة (العامة والمعاملات والمعدل)
    private TextView tvTotalMarks, tvTotalCoefficients, tvAverage;
    // تعريف حقول إدخال العلامات لشعبة الرياضيات
    private EditText edtMath, edtPhysics, edtScience, edtArabic, edtFrench, edtEnglish, edtPhilosophy, edtHistory, edtIslamic, edtSport, edtAmazigh;
    // تعريف نصوص عرض مجاميع المواد المضروبة في المعامل
    private TextView tvResultMath, tvResultPhysics, tvResultScience, tvResultArabic, tvResultFrench, tvResultEnglish, tvResultPhilosophy, tvResultHistory, tvResultIslamic, tvResultSport, tvResultAmazigh;
    // عناصر المواد الاختيارية
    private CheckBox chkSport, chkAmazigh;
    private TableRow rowSport, rowAmazigh;
    // المعاملات الثابتة لشعبة الرياضيات (المجموع الأساسي للمواد الإجبارية هو 29)
    private final int COEFF_MATH = 7;
    private final int COEFF_PHYSICS = 6;
    private final int COEFF_SCIENCE = 2;
    private final int COEFF_ARABIC = 3;
    private final int COEFF_FRENCH = 2;
    private final int COEFF_ENGLISH = 2;
    private final int COEFF_PHILOSOPHY = 2;
    private final int COEFF_HISTORY = 2;
    private final int COEFF_ISLAMIC = 2;
    private final int COEFF_SPORT = 1;
    private final int COEFF_AMAZIGH = 2;
    protected void onCreate( Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_math);
        // 1. ربط عناصر العرض والمجاميع العليا
        tvTotalMarks = findViewById(R.id.tvTotalMarks);
        tvTotalCoefficients = findViewById(R.id.tvTotalCoefficients);
        tvAverage = findViewById(R.id.tvAverage);
        // 2. ربط حقول الإدخال ومجاميع المواد
        edtMath = findViewById(R.id.edtMath);
        tvResultMath = findViewById(R.id.tvResultMath);
        edtPhysics = findViewById(R.id.edtPhysics);
        tvResultPhysics = findViewById(R.id.tvResultPhysics);
        edtScience = findViewById(R.id.edtScience);
        tvResultScience = findViewById(R.id.tvResultScience);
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
        // 3. ربط عناصر المواد الاختيارية
        chkSport = findViewById(R.id.chkSport);
        chkAmazigh = findViewById(R.id.chkAmazigh);
        rowSport = findViewById(R.id.rowSport);
        rowAmazigh = findViewById(R.id.rowAmazigh);
        edtSport = findViewById(R.id.edtSport);
        tvResultSport = findViewById(R.id.tvResultSport);
        edtAmazigh = findViewById(R.id.edtAmazigh);
        tvResultAmazigh = findViewById(R.id.tvResultAmazigh);
        // 4. إعداد مستمعات التغيير التلقائي للحقول الإجبارية
        setupTextWatcher(edtMath);
        setupTextWatcher(edtPhysics);
        setupTextWatcher(edtScience);
        setupTextWatcher(edtArabic);
        setupTextWatcher(edtFrench);
        setupTextWatcher(edtEnglish);
        setupTextWatcher(edtPhilosophy);
        setupTextWatcher(edtHistory);
        setupTextWatcher(edtIslamic);
        setupTextWatcher(edtSport);
        setupTextWatcher(edtAmazigh);

        // 5. التحكم الديناميكي في إظهار وإخفاء أسطر المواد الاختيارية واحتسابها
        chkSport.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    rowSport.setVisibility(View.VISIBLE);
                } else {
                    rowSport.setVisibility(View.GONE);
                    edtSport.setText(""); // تفريغ الحقل عند الإخفاء لإخراجه من الحساب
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
                    edtAmazigh.setText(""); // تفريغ الحقل عند الإخفاء لإخراجه من الحساب
                }
                calculateResult();
            }
        });

        // تشغيل الحساب المبدئي (سيكون 0 في البداية)
        calculateResult();
    }

    // ميثود مساعدة لإضافة الـ TextWatcher لكل حقل لمنع تكرار الكود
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

    // الميثود الأساسية المسؤولة عن الحساب اللحظي والتحديث الفوري
    private void calculateResult() {
        // قراءة قيم الحقول مع تحويل الفراغ إلى صفر
        double math = getMark(edtMath);
        double physics = getMark(edtPhysics);
        double science = getMark(edtScience);
        double arabic = getMark(edtArabic);
        double french = getMark(edtFrench);
        double english = getMark(edtEnglish);
        double philosophy = getMark(edtPhilosophy);
        double history = getMark(edtHistory);
        double islamic = getMark(edtIslamic);

        // حساب جداء كل مادة في معاملها الخاص بشعبة الرياضيات وعرضه في عمود "المجموع"
        double resMath = math * COEFF_MATH;
        double resPhysics = physics * COEFF_PHYSICS;
        double resScience = science * COEFF_SCIENCE;
        double resArabic = arabic * COEFF_ARABIC;
        double resFrench = french * COEFF_FRENCH;
        double resEnglish = english * COEFF_ENGLISH;
        double resPhilosophy = philosophy * COEFF_PHILOSOPHY;
        double resHistory = history * COEFF_HISTORY;
        double resIslamic = islamic * COEFF_ISLAMIC;

        tvResultMath.setText(String.format(Locale.US, "%.2f", resMath));
        tvResultPhysics.setText(String.format(Locale.US, "%.2f", resPhysics));
        tvResultScience.setText(String.format(Locale.US, "%.2f", resScience));
        tvResultArabic.setText(String.format(Locale.US, "%.2f", resArabic));
        tvResultFrench.setText(String.format(Locale.US, "%.2f", resFrench));
        tvResultEnglish.setText(String.format(Locale.US, "%.2f", resEnglish));
        tvResultPhilosophy.setText(String.format(Locale.US, "%.2f", resPhilosophy));
        tvResultHistory.setText(String.format(Locale.US, "%.2f", resHistory));
        tvResultIslamic.setText(String.format(Locale.US, "%.2f", resIslamic));

        // حساب المجموع الابتدائي للمعاملات والنقاط للمواد الإجبارية
        int totalCoefficients = COEFF_MATH + COEFF_PHYSICS + COEFF_SCIENCE + COEFF_ARABIC + COEFF_FRENCH + COEFF_ENGLISH + COEFF_PHILOSOPHY + COEFF_HISTORY + COEFF_ISLAMIC;
        double totalMarks = resMath + resPhysics + resScience + resArabic + resFrench + resEnglish + resPhilosophy + resHistory + resIslamic;

        // التحقق من مادة التربية البدنية الاختيارية
        if (chkSport.isChecked()) {
            double sport = getMark(edtSport);
            double resSport = sport * COEFF_SPORT;
            tvResultSport.setText(String.format(Locale.US, "%.2f", resSport));
            totalMarks += resSport;
            totalCoefficients += COEFF_SPORT;
        } else {
            tvResultSport.setText("0.00");
        }

        // التحقق من مادة اللغة الأمازيغية الاختيارية
        if (chkAmazigh.isChecked()) {
            double amazigh = getMark(edtAmazigh);
            double resAmazigh = amazigh * COEFF_AMAZIGH;
            tvResultAmazigh.setText(String.format(Locale.US, "%.2f", resAmazigh));
            totalMarks += resAmazigh;
            totalCoefficients += COEFF_AMAZIGH;
        } else {
            tvResultAmazigh.setText("0.00");
        }

        // حساب المعدل النهائي وعرض النتائج في الأعلى فوراً
        double average = totalCoefficients > 0 ? totalMarks / totalCoefficients : 0.0;

        tvTotalMarks.setText(String.format(Locale.US, "%.2f", totalMarks));
        tvTotalCoefficients.setText(String.valueOf(totalCoefficients));
        tvAverage.setText(String.format(Locale.US, "%.2f", average));
    }

    // دالة مساعدة لتحويل النص المدخل إلى رقم double آمن
    private double getMark(EditText editText) {
        String text = editText.getText().toString().trim();
        if (text.isEmpty()) {
            return 0.0;
        }
        try {
            double mark = Double.parseDouble(text);
            if(mark > 20.0){
                editText.setText("");
                return 0.0;
            }
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}