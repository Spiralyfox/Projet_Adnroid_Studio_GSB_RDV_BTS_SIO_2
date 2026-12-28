package com.example.gsb_rdv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class  MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void clicAddPro(View view) {
        Intent intent = new Intent(this, MenuAddProActivity.class);
        startActivity(intent);
    }
    public void clicTakeRDV(View view) {
        Intent intent = new Intent(this, MenuTakeRDVActivity.class);
        startActivity(intent);
    }
    public void clicShowPro(View view) {
        Intent intent = new Intent(this, MenuShowProActivity.class);
        startActivity(intent);
    }
    public void clicCalendar(View view) {
        Intent intent = new Intent(this, MenuCalendarActivity.class);
        startActivity(intent);
    }

}