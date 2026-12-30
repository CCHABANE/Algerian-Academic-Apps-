package com.example.myapplication;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
public class MainActivity2 extends AppCompatActivity {
    // [المكان 1]: تعريف الحقول في الأعلى ليسهل استخدامها في الحساب اللحظي دون تكرار
    private TextInputEditText asd1Exam, asd1Td, asd1Tp;
    private TextInputEditText anal1Exam, anal1Td;
    private TextInputEditText alg1Exam, alg1Td;
    private TextInputEditText arch1Exam, arch1Td;
    private TextInputEditText softExam, lang1Exam;
    private TextInputEditText phys1Exam, phys1Td;
    private boolean isResetting = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        // ربط المتغيرات بالـ ID الخاصة بها في الـ XML
        asd1Exam = findViewById(R.id.ASDEXAM); asd1Td = findViewById(R.id.ASDTD); asd1Tp = findViewById(R.id.ASDTP);
        anal1Exam = findViewById(R.id.ANAL1EXAM); anal1Td = findViewById(R.id.ANAL1TD);
        alg1Exam = findViewById(R.id.ALG1EXAM); alg1Td = findViewById(R.id.ALG1TD);
        arch1Exam = findViewById(R.id.ARCH1EXAM); arch1Td = findViewById(R.id.ARCH1TD);
        softExam = findViewById(R.id.SOFTEXAM);
        lang1Exam = findViewById(R.id.LANG1EXAM);
        phys1Exam = findViewById(R.id.PHYS1EXAM);
        phys1Td = findViewById(R.id.PHYS1TD);
        // [المكان 2]: تركيب "الحسّاس اللحظي" على كل الحقول فور تشغيل الشاشة
        setupInstantCalculation(asd1Exam); setupInstantCalculation(asd1Td); setupInstantCalculation(asd1Tp);
        setupInstantCalculation(anal1Exam); setupInstantCalculation(anal1Td);
        setupInstantCalculation(alg1Exam); setupInstantCalculation(alg1Td);
        setupInstantCalculation(arch1Exam); setupInstantCalculation(arch1Td);
        setupInstantCalculation(softExam);
        setupInstantCalculation(lang1Exam);
        setupInstantCalculation(phys1Exam);
        setupInstantCalculation(phys1Td);
    }
    // دالة المراقبة: مهمتها تركيب الـ TextWatcher على أي حقل نمرره لها
    private void setupInstantCalculation(TextInputEditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // فور حدوث أي تعديل (كتابة أو مسح)، قم بتشغيل دالة الحساب فوراً
                calculateEverything();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    // [المكان 3]: دالة الحساب الشاملة واللحظية للمعدل والرصيد
    private void calculateEverything() {
        // ضع هذه الأسطر في بداية دالة الحساب اللحظي المعتادة لديك
// ==================== [ مادة ASD 1 ] ====================
        String asdExamText = asd1Exam.getText().toString().trim();
        if (!asdExamText.isEmpty() && Double.parseDouble(asdExamText) > 20) {
            asd1Exam.setText("");
            return;
        }
        String asdTdText = asd1Td.getText().toString().trim();
        if (!asdTdText.isEmpty() && Double.parseDouble(asdTdText) > 20) {
            asd1Td.setText("");
            return;
        }
        String asdTpText = asd1Tp.getText().toString().trim();
        if (!asdTpText.isEmpty() && Double.parseDouble(asdTpText) > 20) {
            asd1Tp.setText("");
            return;
        }
// ==================== [ مادة Analyse 1 ] ====================
        String analExamText = anal1Exam.getText().toString().trim();
        if (!analExamText.isEmpty() && Double.parseDouble(analExamText) > 20) {
            anal1Exam.setText("");
            return;
        }
        String analTdText = anal1Td.getText().toString().trim();
        if (!analTdText.isEmpty() && Double.parseDouble(analTdText) > 20) {
            anal1Td.setText("");
            return;
        }
// ==================== [ مادة Algèbre 1 ] ====================
        String algExamText = alg1Exam.getText().toString().trim();
        if (!algExamText.isEmpty() && Double.parseDouble(algExamText) > 20) {
            alg1Exam.setText("");
            return;
        }
        String algTdText = alg1Td.getText().toString().trim();
        if (!algTdText.isEmpty() && Double.parseDouble(algTdText) > 20) {
            alg1Td.setText("");
            return;
        }
// ==================== [ مادة Architecture 1 ] ====================
        String archExamText = arch1Exam.getText().toString().trim();
        if (!archExamText.isEmpty() && Double.parseDouble(archExamText) > 20) {
            arch1Exam.setText("");
            return;
        }
        String archTdText = arch1Td.getText().toString().trim();
        if (!archTdText.isEmpty() && Double.parseDouble(archTdText) > 20) {
            arch1Td.setText("");
            return;
        }
// ==================== [ مادة Software ] ====================
        String softExamText = softExam.getText().toString().trim();
        if (!softExamText.isEmpty() && Double.parseDouble(softExamText) > 20) {
            softExam.setText("");
            return;
        }
// ==================== [ مادة Langue 1 ] ====================
        String langExamText = lang1Exam.getText().toString().trim();
        if (!langExamText.isEmpty() && Double.parseDouble(langExamText) > 20) {
            lang1Exam.setText("");
            return;
        }
        String examText = phys1Exam.getText().toString().trim();
// تحقق: إذا لم يكن فارغاً، وإذا كان الرقم المدخل أكبر من 20
        if (!examText.isEmpty() && Double.parseDouble(examText) > 20) {
            phys1Exam.setText("");
            return; // اخرج فوراً لمنع التكرار والانهيار
        }
        String tdText = phys1Td.getText().toString().trim();
        if (!tdText.isEmpty() && Double.parseDouble(tdText) > 20) {
            phys1Td.setText("");
            return; // اخرج فوراً
        }
// هنا يكمل كود الحساب اللحظي القديم الخاص بك كالمعتاد...
        // 1. تصفير الـ TextView الخاص بالرصيد في البداية حتى لا تتراكم الأرصدة مع كل نقرة زر
        ((TextView) findViewById(R.id.creditresult)).setText("0");
        double totalPoints = 0;
        // --- مادة 1: ASD1 (الرصيد: 7 | المعامل: 5) ---
        double examResult = asd1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(asd1Exam.getText().toString().trim());
        double tdAsdResult = asd1Td.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(asd1Td.getText().toString().trim());
        double tpAsdResult = asd1Tp.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(asd1Tp.getText().toString().trim());
        double asd1Note = 0.6 * examResult + 0.2 * tdAsdResult + 0.2 * tpAsdResult;
        totalPoints += asd1Note * 5;
        if (asd1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 7));
        }
        // --- مادة 2: Analyse 1 (الرصيد: 6 | المعامل: 4) ---
        double analEx = anal1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(anal1Exam.getText().toString().trim());
        double analTd = anal1Td.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(anal1Td.getText().toString().trim());
        double anal1Note = analEx * 0.6 + analTd * 0.4;
        totalPoints += anal1Note * 4;
        if (anal1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 6));
        }
        // --- مادة 3: Algebra 1 (الرصيد: 4 | المعامل: 2) ---
        double algEx = alg1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(alg1Exam.getText().toString().trim());
        double algTd = alg1Td.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(alg1Td.getText().toString().trim());
        double alg1Note = algEx * 0.6 + algTd * 0.4;
        totalPoints += alg1Note * 2;
        if (alg1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 4));
        }
        // --- مادة 4: SM 1 / بنية الآلة (الرصيد: 5 | المعامل: 3) ---
        double archEx = arch1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(arch1Exam.getText().toString().trim());
        double archTd = arch1Td.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(arch1Td.getText().toString().trim());
        double arch1Note = archEx * 0.6 + archTd * 0.4;
        totalPoints += arch1Note * 3;
        if (arch1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 5));
        }
        // --- مادة 5: Open sources (الرصيد: 2 | المعامل: 1) ---
        double softNote = softExam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(softExam.getText().toString().trim());
        totalPoints += softNote * 1;
        if (softNote >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 2));
        }
        // --- مادة 6: English 1 (الرصيد: 2 | المعامل: 1) ---
        double lang1Note = lang1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(lang1Exam.getText().toString().trim());
        totalPoints += lang1Note * 1;
        if (lang1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 2));
        }
        // --- مادة الفيزياء: Physics 1 (الرصيد: 4 | المعامل: 2) ---
        double physEx = phys1Exam.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(phys1Exam.getText().toString().trim());
        double physTd = phys1Td.getText().toString().trim().isEmpty() ? 0 : Double.parseDouble(phys1Td.getText().toString().trim());
        double phys1Note = physEx * 0.6 + physTd * 0.4;
        totalPoints += phys1Note * 2; // إضافة العلامة × المعامل (2)
        if (phys1Note >= 10) {
            double currentCredit = Double.parseDouble(((TextView) findViewById(R.id.creditresult)).getText().toString());
            ((TextView) findViewById(R.id.creditresult)).setText(String.valueOf(currentCredit + 4));
        }
        // --- الحساب النهائي للمعدل العام وعرضه بالـ ID المباشر ---
        double gpa = totalPoints / 18; // تم تقسيمها على 18 بناءً على ملاحظتك بوجود مادة ناقصة معاملها 2
        ((TextView) findViewById(R.id.GPAresult)).setText(String.format("%.2f", gpa));
    }
}