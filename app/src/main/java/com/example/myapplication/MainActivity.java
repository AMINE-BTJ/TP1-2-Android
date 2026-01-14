package com.example.myapplication;

import static androidx.core.content.PackageManagerCompat.LOG_TAG;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    CheckBox cbA , cbB , cbC;
    TextView tvTotal ;
    String flavor = BuildConfig.FLAVOR;
    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        cbA = findViewById(R.id.cbOptionA );
        cbB= findViewById(R.id.cbOptionB);
        cbC = findViewById(R.id.cbOptionC);
        tvTotal = findViewById(R.id.tvTotal );

        TextView tvWelcome = findViewById(R.id.tvWelcome);

        String user = getIntent().getStringExtra("username");

        tvWelcome.setText("Bonjour " + user);
        if("admin".equals(flavor)){
            Log.d(LOG_TAG,"Mode ADMIN actif");
            tvWelcome.setText("Bienvenue Admin");
        }else if("student".equals(flavor)){
            Log.d(LOG_TAG, "Mode STUDENT actif");
            tvWelcome.setText("Bienvenue Étudiant");
        }else{
            Log.d(LOG_TAG, "Flavor inconnue : "+flavor);
        }

        cbA.setOnCheckedChangeListener((btn, isChecked) -> calculerTotal());
        cbB.setOnCheckedChangeListener((btn, isChecked) -> calculerTotal());
        cbC.setOnCheckedChangeListener((btn, isChecked) -> calculerTotal());



    }
    private void calculerTotal() {


        int total = 0;
        if (cbA.isChecked()) total += 50; // [cite: 221]
        if (cbB.isChecked()) total += 30; // [cite: 221]
        if (cbC.isChecked()) total += 20; // [cite: 221]

        tvTotal.setText("Total : " + total + " DH"); // Mise à jour de l'affichage [cite: 229]
    }

}