// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

// F1 - Inscription : les champs changent selon le type de compte (RadioButton)
public class InscriptionActivity extends AppCompatActivity {

    private AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscription);
        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();

        RadioGroup rgType = findViewById(R.id.rgType);
        View layoutClient = findViewById(R.id.layoutClient);
        View layoutEntreprise = findViewById(R.id.layoutEntreprise);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etMotDePasse = findViewById(R.id.etMotDePasse);
        EditText etTelephone = findViewById(R.id.etTelephone);
        EditText etNomClient = findViewById(R.id.etNomClient);
        EditText etVilleClient = findViewById(R.id.etVilleClient);
        EditText etNomEntreprise = findViewById(R.id.etNomEntreprise);
        EditText etSecteur = findViewById(R.id.etSecteur);
        EditText etRc = findViewById(R.id.etRc);
        EditText etAnnee = findViewById(R.id.etAnnee);
        Button btnInscrire = findViewById(R.id.btnInscrire);
        Button btnRetour = findViewById(R.id.btnRetour);

        // Afficher les champs correspondant au type choisi
        rgType.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbClient) {
                layoutClient.setVisibility(View.VISIBLE);
                layoutEntreprise.setVisibility(View.GONE);
            } else {
                layoutClient.setVisibility(View.GONE);
                layoutEntreprise.setVisibility(View.VISIBLE);
            }
        });

        btnRetour.setOnClickListener(v -> finish());

        btnInscrire.setOnClickListener(v -> {
            boolean estClient = rgType.getCheckedRadioButtonId() == R.id.rbClient;
            String email = etEmail.getText().toString().trim();
            String mdp = etMotDePasse.getText().toString();
            String tel = etTelephone.getText().toString().trim();

            // Validation des champs communs
            if (email.isEmpty() || mdp.isEmpty() || tel.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!email.contains("@") || !email.contains(".")) {
                Toast.makeText(this, "Email invalide", Toast.LENGTH_SHORT).show();
                return;
            }
            if (mdp.length() < 4) {
                Toast.makeText(this, "Mot de passe : 4 caractères minimum", Toast.LENGTH_SHORT).show();
                return;
            }
            if (db.utilisateurDAO().compterEmail(email) > 0) {
                Toast.makeText(this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
                return;
            }

            Utilisateur u;
            if (estClient) {
                String nom = etNomClient.getText().toString().trim();
                String ville = etVilleClient.getText().toString().trim();
                if (nom.isEmpty() || ville.isEmpty()) {
                    Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }
                u = new Utilisateur(email, mdp, Session.CLIENT, nom, tel, ville);
            } else {
                String nom = etNomEntreprise.getText().toString().trim();
                String secteur = etSecteur.getText().toString().trim();
                String rc = etRc.getText().toString().trim();
                String annee = etAnnee.getText().toString().trim();
                if (nom.isEmpty() || secteur.isEmpty() || rc.isEmpty() || annee.isEmpty()) {
                    Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }
                u = new Utilisateur(email, mdp, Session.ENTREPRISE, nom, tel, "");
                u.secteur = secteur;
                u.rc = rc;
                u.annee = annee;
            }
            // Enregistrement du compte avec le DAO Room
            if (db.utilisateurDAO().ajouterUtilisateur(u) == -1) {
                Toast.makeText(this, "Erreur lors de la création du compte", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Compte créé, vous pouvez vous connecter", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(InscriptionActivity.this, LoginActivity.class);
            intent.putExtra("EMAIL", email);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onDestroy() {
        if (db != null) db.close();
        super.onDestroy();
    }
}
