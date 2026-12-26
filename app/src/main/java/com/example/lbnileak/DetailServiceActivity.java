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
import androidx.room.Room;

// F3 - Détail d'une annonce + accès à la discussion + ajout à l'historique
public class DetailServiceActivity extends AppCompatActivity {

    private AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_service);

        // Données envoyées par AccueilActivity
        Intent recu = getIntent();
        long id = recu.getLongExtra("ID", -1);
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

        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();
        Service service = db.serviceDAO().getService(id);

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
            ivService.setImageResource(Session.imageDe(service.image));
        }
        tvTitre.setText(titre);
        tvCategorieQualite.setText(categorie + " • " + qualite);
        tvEntreprise.setText("🏗️ " + entreprise);
        tvDescription.setText(description);
        tvInfos.setText("📍 " + ville + " — " + adresse + "\n📞 " + telephone + "\n✉️ " + email);
        tvPrix.setText(prix);

        Utilisateur courant = Session.utilisateurCourant;
        if (courant != null && courant.type.equals(Session.CLIENT) && service != null) {
            // L'annonce consultée est ajoutée à l'historique du client
            if (db.historiqueDAO().compter(courant.email, service.id) == 0) {
                db.historiqueDAO().ajouterHistorique(new Historique(courant.email, service.id));
            }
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
            if (service == null) {
                return;
            }
            // Conversation existante ou nouvelle conversation
            Conversation c = db.conversationDAO().trouverConversation(courant.email,
                    service.emailEntreprise, service.titre);
            long idConversation;
            if (c != null) {
                idConversation = c.id;
            } else {
                idConversation = db.conversationDAO().ajouterConversation(new Conversation(courant.email,
                        courant.nom, service.emailEntreprise, service.entreprise, service.titre));
            }
            Intent intent = new Intent(DetailServiceActivity.this, DiscussionActivity.class);
            intent.putExtra("INTERLOCUTEUR", entreprise);
            intent.putExtra("TITRE", titre);
            intent.putExtra("ID_CONVERSATION", idConversation);
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    @Override
    protected void onDestroy() {
        if (db != null) db.close();
        super.onDestroy();
    }
}
