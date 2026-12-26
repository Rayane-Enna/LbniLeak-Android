// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

// F1 - Connexion
public class LoginActivity extends AppCompatActivity {

    private AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etMotDePasse = findViewById(R.id.etMotDePasse);
        Button btnConnexion = findViewById(R.id.btnConnexion);
        Button btnCreerCompte = findViewById(R.id.btnCreerCompte);

        // Email envoyé par l'inscription (pré-remplissage)
        String emailRecu = getIntent().getStringExtra("EMAIL");
        if (emailRecu != null) {
            etEmail.setText(emailRecu);
        }

        btnConnexion.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String mdp = etMotDePasse.getText().toString();

            // Validation des saisies
            if (email.isEmpty() || mdp.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir l'email et le mot de passe", Toast.LENGTH_SHORT).show();
                return;
            }
            Utilisateur u = db.utilisateurDAO().connecter(email, mdp);
            if (u == null) {
                Toast.makeText(this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show();
                return;
            }
            Session.utilisateurCourant = u;

            Intent intent = new Intent(LoginActivity.this, AccueilActivity.class);
            intent.putExtra("EMAIL", u.email);
            intent.putExtra("TYPE", u.type);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnCreerCompte.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, InscriptionActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onDestroy() {
        if (db != null) db.close();
        super.onDestroy();
    }
}
