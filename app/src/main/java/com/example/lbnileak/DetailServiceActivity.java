// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// F3 - Détail d'une annonce + accès à la discussion + ajout à l'historique
public class DetailServiceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_service);

        // Données envoyées par AccueilActivity
        Intent recu = getIntent();
        int id = recu.getIntExtra("ID", -1);
        String titre = recu.getStringExtra("TITRE");
        String entreprise = recu.getStringExtra("ENTREPRISE");
        String categorie = recu.getStringExtra("CATEGORIE");
        String qualite = recu.getStringExtra("QUALITE");
        String ville = recu.getStringExtra("VILLE");
        String adresse = recu.getStringExtra("ADRESSE");
        String prix = recu.getStringExtra("PRIX");
        String description = recu.getStringExtra("DESCRIPTION");
        String telephone = recu.getStringExtra("TELEPHONE");
        String email = recu.getStringExtra("EMAIL");

        Service service = DonneesFictives.trouverService(id);

        ImageView ivService = findViewById(R.id.ivService);
        TextView tvTitre = findViewById(R.id.tvTitre);
        TextView tvCategorieQualite = findViewById(R.id.tvCategorieQualite);
        TextView tvEntreprise = findViewById(R.id.tvEntreprise);
        TextView tvDescription = findViewById(R.id.tvDescription);
        TextView tvInfos = findViewById(R.id.tvInfos);
        TextView tvPrix = findViewById(R.id.tvPrix);
        Button btnContacter = findViewById(R.id.btnContacter);
        Button btnRetour = findViewById(R.id.btnRetour);

        if (service != null) {
            ivService.setImageResource(service.image);
        }
        tvTitre.setText(titre);
        tvCategorieQualite.setText(categorie + " • " + qualite);
        tvEntreprise.setText("🏗️ " + entreprise);
        tvDescription.setText(description);
        tvInfos.setText("📍 " + ville + " — " + adresse + "\n📞 " + telephone + "\n✉️ " + email);
        tvPrix.setText(prix);

        Utilisateur courant = DonneesFictives.utilisateurCourant;
        if (courant != null && courant.type.equals(DonneesFictives.CLIENT) && service != null) {
            // L'annonce consultée est ajoutée à l'historique du client
            DonneesFictives.ajouterHistorique(courant.email, service);
        } else if (courant != null) {
            // Une entreprise ne contacte pas une autre entreprise
            btnContacter.setVisibility(View.GONE);
        }

        btnContacter.setOnClickListener(v -> {
            if (courant == null) {
                // Visiteur non connecté : il doit se connecter pour discuter
                Toast.makeText(this, "Connectez-vous pour contacter l'entreprise", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(DetailServiceActivity.this, LoginActivity.class));
                return;
            }
            Conversation c = DonneesFictives.trouverOuCreerConversation(courant, service);
            Intent intent = new Intent(DetailServiceActivity.this, DiscussionActivity.class);
            intent.putExtra("INTERLOCUTEUR", entreprise);
            intent.putExtra("TITRE", titre);
            intent.putExtra("INDEX", DonneesFictives.conversations.indexOf(c));
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }
}
