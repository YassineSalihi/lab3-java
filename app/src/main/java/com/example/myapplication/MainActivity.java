package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nom, email, phone, adresse, ville;

    private Button btnEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nom = findViewById(R.id.nom);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        adresse = findViewById(R.id.adresse);
        ville = findViewById(R.id.ville);
        btnEnvoyer = findViewById(R.id.btnEnvoyer);

        btnEnvoyer.setOnClickListener(v -> {
            String sNom = nom.getText().toString().trim();
            String sEmail   = email.getText().toString().trim();
            String sPhone   = phone.getText().toString().trim();
            String sAdresse = adresse.getText().toString().trim();
            String sVille   = ville.getText().toString().trim();

            if (sNom.isEmpty() || sEmail.isEmpty()){
                Toast.makeText(this, "Nom et email obligatoires.", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent bda = new Intent(MainActivity.this, Screen2Activity.class);

            bda.putExtra("nom", sNom);
            bda.putExtra("email", sEmail);
            bda.putExtra("phone", sPhone);
            bda.putExtra("adresse", sAdresse);
            bda.putExtra("ville", sVille);

            startActivity(bda);
        });
    }
}
