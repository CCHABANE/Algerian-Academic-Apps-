package com.example.myapplication;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import java.util.Locale;
public class Semester2Activity extends AppCompatActivity {
    // الخانات الخاصة بالامتحانات والـ TD والـ TP
    private EditText asd2Exam, asd2Td, asd2Tp;
    private EditText anal2Exam, anal2Td;
    private EditText alg2Exam, alg2Td;
    private EditText sm2Exam, sm2Td;
    private EditText phys2Exam, phys2Td;
    private EditText logMathsExam, logMathsTd; // إضافة Td لـ Log Maths
    private EditText aiExam, aiTp;              // إضافة Tp لـ AI
    private TextView gpaResult, creditResult;
    // المعاملات الرسمية
    private final double COEF_ASD2 = 5.0;
    private final double COEF_ANAL2 = 4.0;
    private final double COEF_ALG2 = 2.0;
    private final double COEF_SM2 = 3.0;
    private final double COEF_PHYS2 = 2.0;
    private final double COEF_LOG_MATHS = 1.0;
    private final double COEF_AI = 1.0;
    private final double TOTAL_COEF = 18.0;
    // الأرصدة الرسمية (Credits)
    private final int CREDIT_ASD2 = 7;
    private final int CREDIT_ANAL2 = 6;
    private final int CREDIT_ALG2 = 4;
    private final int CREDIT_SM2 = 5;
    private final int CREDIT_PHYS2 = 4;
    private final int CREDIT_LOG_MATHS = 2;
    private final int CREDIT_AI = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_semester2);
        // 1. ربط العناصر
        gpaResult = findViewById(R.id.GPAresult);
        creditResult = findViewById(R.id.creditresult);
        asd2Exam = findViewById(R.id.ASD2EXAM);
        asd2Td = findViewById(R.id.ASD2TD);
        asd2Tp = findViewById(R.id.ASD2TP);
        anal2Exam = findViewById(R.id.ANAL2EXAM);
        anal2Td = findViewById(R.id.ANAL2TD);
        alg2Exam = findViewById(R.id.ALG2EXAM);
        alg2Td = findViewById(R.id.ALG2TD);
        sm2Exam = findViewById(R.id.SM2EXAM);
        sm2Td = findViewById(R.id.SM2TD);
        phys2Exam = findViewById(R.id.PHYS2EXAM);
        phys2Td = findViewById(R.id.PHYS2TD);
        logMathsExam = findViewById(R.id.LOGMATHSEXAM);
        logMathsTd = findViewById(R.id.LOGMATHSTD); // ربط عنصر TD لـ Log Maths
        aiExam = findViewById(R.id.AIEXAM);
        aiTp = findViewById(R.id.AITP);             // ربط عنصر TP لـ AI
        // 2. مصفوفة تضم جميع الخانات للتكرار السريع
        EditText[] allInputs = {
                asd2Exam, asd2Td, asd2Tp,
                anal2Exam, anal2Td,
                alg2Exam, alg2Td,
                sm2Exam, sm2Td,
                phys2Exam, phys2Td,
                logMathsExam, logMathsTd,
                aiExam, aiTp
        };
        // 3. ربط التحقق والحساب اللحظي بكل الخانات
        for (EditText input : allInputs) {
            if (input != null) {
                setupMaxScoreAndRealtime(input);
            }
        }
    }
    // دالة تجمع بين مسح القيمة الزائدة والحساب اللحظي
    private void setupMaxScoreAndRealtime(EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString().trim();
                if (!input.isEmpty()) {
                    try {
                        double value = Double.parseDouble(input);
                        if (value > 20) {
                            editText.setText(""); // مسح النص الزائد
                            return; // التوقف حتى لا يتم حساب القيمة الخاطئة
                        }
                    } catch (NumberFormatException ignored) {}
                }
                // إعادة حساب المعدل فورياً عند كل تغيير
                calculateS2GPA();
            }
        });
    }
    private void calculateS2GPA() {
        // 1. حساب معدل كل مادة وفق قوانين LMD
        double avgASD2 = calcModuleAvg(parseNote(asd2Exam), parseNote(asd2Td), parseNote(asd2Tp), true, true);
        double avgAnal2 = calcModuleAvg(parseNote(anal2Exam), parseNote(anal2Td), 0, true, false);
        double avgAlg2 = calcModuleAvg(parseNote(alg2Exam), parseNote(alg2Td), 0, true, false);
        double avgSM2 = calcModuleAvg(parseNote(sm2Exam), parseNote(sm2Td), 0, true, false);
        double avgPhys2 = calcModuleAvg(parseNote(phys2Exam), parseNote(phys2Td), 0, true, false);
        // تعديل الحساب وفقاً لمكونات المواد الجديدة
        double avgLogMaths = calcModuleAvg(parseNote(logMathsExam), parseNote(logMathsTd), 0, true, false); // Exam + TD
        double avgAI = calcModuleAvg(parseNote(aiExam), 0, parseNote(aiTp), false, true);                  // Exam + TP
        // 2. حساب المجموع الكلي للنقاط الموزونة
        double totalPoints = (avgASD2 * COEF_ASD2) +
                (avgAnal2 * COEF_ANAL2) +
                (avgAlg2 * COEF_ALG2) +
                (avgSM2 * COEF_SM2) +
                (avgPhys2 * COEF_PHYS2) +
                (avgLogMaths * COEF_LOG_MATHS) +
                (avgAI * COEF_AI);
        double gpa = totalPoints / TOTAL_COEF;
        // 3. حساب الأرصدة المكتسبة (Credits)
        int totalCredits = 0;
        if (gpa >= 10.0) {
            totalCredits = 30; // إذا كان المعدل العام >= 10 يُمنح السداسي كاملاً
        } else {
            if (avgASD2 >= 10.0) totalCredits += CREDIT_ASD2;
            if (avgAnal2 >= 10.0) totalCredits += CREDIT_ANAL2;
            if (avgAlg2 >= 10.0) totalCredits += CREDIT_ALG2;
            if (avgSM2 >= 10.0) totalCredits += CREDIT_SM2;
            if (avgPhys2 >= 10.0) totalCredits += CREDIT_PHYS2;
            if (avgLogMaths >= 10.0) totalCredits += CREDIT_LOG_MATHS;
            if (avgAI >= 10.0) totalCredits += CREDIT_AI;
        }
        // 4. تحديث الواجهة
        gpaResult.setText(String.format(Locale.US, "%.2f", gpa));
        creditResult.setText(String.valueOf(totalCredits));
    }
    // دالة مساعدة لحساب معدل المادة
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
}