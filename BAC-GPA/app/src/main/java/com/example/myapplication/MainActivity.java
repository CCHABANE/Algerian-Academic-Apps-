package com.example.myapplication;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnScience, btnMath, btnTechnical;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. ربط أزرار الشعب من الواجهة الرئيسية فقط
        btnScience = findViewById(R.id.btnScience);
        btnMath = findViewById(R.id.btnMath);
        btnTechnical = findViewById(R.id.btnMatech);

        // 2. الانتقال إلى شعبة العلوم التجريبية
        btnScience.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // تأكد من أن اسم كلاس العلوم عندك مطابق لـ ScienceActivity
                Intent intent = new Intent(MainActivity.this,CalculationActivity.class);
                startActivity(intent);
            }
        });

        // 3. الانتقال إلى شعبة الرياضيات
        btnMath.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MathActivity.class);
                startActivity(intent);
            }
        });

        // 4. الانتقال إلى شعبة تقني رياضي
        btnTechnical.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TechnicalActivity.class);
                startActivity(intent);
            }
        });
        Button btnGestion = findViewById(R.id.btnGestion);
        btnGestion.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(MainActivity.this,ManagementActivity.class);
                startActivity(intent);
            }
        });
        Button btnLettre = findViewById(R.id.btnlettre);
        btnLettre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,activity_literature.class);
                startActivity(intent);
            }
        });
        Button btnlangues = findViewById(R.id.btnlangues);
        btnlangues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, languages.class);
                startActivity(intent);
            }
        });
        }
}