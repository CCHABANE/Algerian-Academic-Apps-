package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // إعدادات الحواف الشفافة للنظام
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // تعريف بطاقة السنة الأولى مرة واحدة فقط
        MaterialCardView firstYearCard = findViewById(R.id.first);
        MaterialCardView secondYearCard = findViewById(R.id.second);
        MaterialCardView thirdYearCard = findViewById(R.id.third);

        // عند الضغط على السنة الأولى تظهر النافذة المنبثقة
        firstYearCard.setOnClickListener(v -> {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this);
            View sheetView = getLayoutInflater().inflate(R.layout.smesters, null);
            bottomSheetDialog.setContentView(sheetView);

            // ربط البطاقات الداخلية الموجودة في نافذة smesters.xml
            MaterialCardView cardS1 = sheetView.findViewById(R.id.card_s1);
            MaterialCardView cardS2 = sheetView.findViewById(R.id.card_s2);

            // الانتقال إلى واجهة السداسي الأول عند الضغط على S1
            cardS1.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
                bottomSheetDialog.dismiss(); // إغلاق النافذة المنبثقة
            });

            // حدث الضغط على S2
            cardS2.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, Semester2Activity.class);
                startActivity(intent);
                bottomSheetDialog.dismiss();
            });
            bottomSheetDialog.show();
        });




        secondYearCard.setOnClickListener(v -> {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this);
            View sheetView = getLayoutInflater().inflate(R.layout.smesters, null);
            bottomSheetDialog.setContentView(sheetView);

            // ربط البطاقات الداخلية الموجودة في نافذة smesters.xml
            MaterialCardView cardS1 = sheetView.findViewById(R.id.card_s1);
            MaterialCardView cardS2 = sheetView.findViewById(R.id.card_s2);

            // الانتقال إلى واجهة السداسي الأول عند الضغط على S1
            cardS1.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, Semester3.class);
                startActivity(intent);
                bottomSheetDialog.dismiss(); // إغلاق النافذة المنبثقة
            });

            // حدث الضغط على S2
            cardS2.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, Semester4.class);
                startActivity(intent);
                bottomSheetDialog.dismiss();
            });
            bottomSheetDialog.show();
        });


        thirdYearCard.setOnClickListener(v -> {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this);
            View sheetView = getLayoutInflater().inflate(R.layout.smesters, null);
            bottomSheetDialog.setContentView(sheetView);

            // ربط البطاقات الداخلية الموجودة في نافذة smesters.xml
            MaterialCardView cardS1 = sheetView.findViewById(R.id.card_s1);
            MaterialCardView cardS2 = sheetView.findViewById(R.id.card_s2);

            // الانتقال إلى واجهة السداسي الأول عند الضغط على S1
            cardS1.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, Semester5.class);
                startActivity(intent);
                bottomSheetDialog.dismiss(); // إغلاق النافذة المنبثقة
            });

            // حدث الضغط على S2
            cardS2.setOnClickListener(view -> {
                Intent intent = new Intent(MainActivity.this, Semester6.class);
                startActivity(intent);
                bottomSheetDialog.dismiss();
            });
            bottomSheetDialog.show();
        });
    }
}