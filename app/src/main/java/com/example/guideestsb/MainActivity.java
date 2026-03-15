package com.example.guideestsb;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnPresentation, btnServices, btnSalles, btnContacts;
    FrameLayout contentFrame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contentFrame = findViewById(R.id.contentFrame);

        btnPresentation = findViewById(R.id.btnPresentation);
        btnServices = findViewById(R.id.btnServices);
        btnSalles = findViewById(R.id.btnSalles);
        btnContacts = findViewById(R.id.btnContacts);

        // الصفحة الافتراضية عند التشغيل
        loadPage(R.layout.activity_presentation);

        btnPresentation.setOnClickListener(v -> loadPage(R.layout.activity_presentation));
        btnServices.setOnClickListener(v -> loadPage(R.layout.activity_services));
        btnSalles.setOnClickListener(v -> loadPage(R.layout.activity_salles));
        btnContacts.setOnClickListener(v -> loadPage(R.layout.activity_contacts));
    }

    private void loadPage(int layoutResId) {
        contentFrame.removeAllViews(); // مسح المحتوى القديم
        View view = getLayoutInflater().inflate(layoutResId, contentFrame, false);
        contentFrame.addView(view); // إضافة الصفحة الجديدة
    }
}