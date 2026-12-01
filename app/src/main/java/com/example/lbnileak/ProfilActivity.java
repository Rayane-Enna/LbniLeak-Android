// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// F7 - Profil. Les méthodes du cycle de vie sont redéfinies pour observer (Logcat, filtre "CycleVie")
// ce qui se passe lors d'un changement d'orientation de l'écran.
public class ProfilActivity extends AppCompatActivity {

    private static final String TAG = "CycleVie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);
        Log.d(TAG, "ProfilActivity : onCreate");

        String email = getIntent().getStringExtra("EMAIL");
        String type = getIntent().getStringExtra("TYPE");
        Utilisateur u = DonneesFictives.utilisateurCourant;

        TextView tvInfos = findViewById(R.id.tvInfosProfil);
        Button btnHistorique = findViewById(R.id.btnHistorique);
        Button btnMesServices = findViewById(R.id.btnMesServices);
        Button btnRetour = findViewById(R.id.btnRetour);

        String texte;
        if (DonneesFictives.CLIENT.equals(type)) {
            texte = "Type : Client\nNom : " + u.nom + "\nEmail : " + email
                    + "\nTéléphone : " + u.telephone + "\nVille : " + u.ville;
            btnMesServices.setVisibility(View.GONE);
        } else {
            texte = "Type : Entreprise\nEntreprise : " + u.nom + "\nEmail : " + email
                    + "\nTéléphone : " + u.telephone + "\nSecteur : " + u.secteur
                    + "\nRC : " + u.rc + "\nAnnée de création : " + u.annee;
            btnHistorique.setVisibility(View.GONE);
        }
        tvInfos.setText(texte);

        btnHistorique.setOnClickListener(v ->
                startActivity(new Intent(ProfilActivity.this, HistoriqueActivity.class)));

        btnMesServices.setOnClickListener(v -> {
            Intent intent = new Intent(ProfilActivity.this, MesServicesActivity.class);
            intent.putExtra("ENTREPRISE", u.nom);
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "ProfilActivity : onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "ProfilActivity : onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "ProfilActivity : onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "ProfilActivity : onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "ProfilActivity : onDestroy");
    }
}
