package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {
    // Déclaration des composants [cite: 987-989]
    Switch switchMaintenance;
    Spinner spinnerRole;
    Button btnApply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin); // [cite: 992]

        // Liaison avec le XML [cite: 993-996]
        switchMaintenance = findViewById(R.id.switchMaintenance);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnApply = findViewById(R.id.btnApply);

        // 1. Préparation des données du Spinner [cite: 997-998]
        String[] roles = {"Lecteur", "Modérateur", "Admin"};

        // 2. Création de l'Adapter (Le pont entre données et UI) [cite: 999-1002]
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                roles
        );

        // 3. Application de l'adapter au Spinner [cite: 1003]
        spinnerRole.setAdapter(adapter);

        // 4. Gestion de l'événement de clic [cite: 1004]
        btnApply.setOnClickListener(v -> {
            // Récupération des valeurs [cite: 1006-1007]
            String roleChoisi = spinnerRole.getSelectedItem().toString();
            boolean maintenance = switchMaintenance.isChecked();

            // Création du message de confirmation [cite: 1008-1009]
            String message = "Rôle : " + roleChoisi +
                    " | Maintenance : " + (maintenance ? "ON" : "OFF");


            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        });
    }
}