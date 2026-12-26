// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

// F4 - Discussion directe client / entreprise : messages enregistrés dans SQLite
public class DiscussionActivity extends AppCompatActivity {

    private AppDataBase db;
    private SimpleCursorAdapter adapter;
    private long idConversation;
    private String monEmail;
    private String interlocuteur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discussion);

        // Données reçues
        idConversation = getIntent().getLongExtra("ID_CONVERSATION", -1);
        interlocuteur = getIntent().getStringExtra("INTERLOCUTEUR");
        String titre = getIntent().getStringExtra("TITRE");

        TextView tvInterlocuteur = findViewById(R.id.tvInterlocuteur);
        TextView tvAnnonce = findViewById(R.id.tvAnnonce);
        ListView lvMessages = findViewById(R.id.lvMessages);
        EditText etMessage = findViewById(R.id.etMessage);
        Button btnEnvoyer = findViewById(R.id.btnEnvoyer);
        Button btnRetour = findViewById(R.id.btnRetour);

        if (idConversation == -1 || Session.utilisateurCourant == null) {
            Toast.makeText(this, "Conversation introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvInterlocuteur.setText(interlocuteur);
        tvAnnonce.setText("Annonce : " + titre);
        monEmail = Session.utilisateurCourant.email;
        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();

        // Ligne 1 : "Moi" ou le nom de l'interlocuteur ; ligne 2 : le texte du message
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2,
                db.messageDAO().afficherMessages(idConversation, monEmail, interlocuteur),
                new String[]{"auteur", "texte"},
                new int[]{android.R.id.text1, android.R.id.text2}, 0);
        lvMessages.setAdapter(adapter);

        btnEnvoyer.setOnClickListener(v -> {
            String texte = etMessage.getText().toString().trim();
            if (texte.isEmpty()) {
                Toast.makeText(this, "Le message est vide", Toast.LENGTH_SHORT).show();
                return;
            }
            // INSERT du message, puis nouveau SELECT pour actualiser la liste
            if (db.messageDAO().ajouterMessage(new Message(idConversation, monEmail, texte)) == -1) {
                Toast.makeText(this, "Échec de l'envoi", Toast.LENGTH_SHORT).show();
                return;
            }
            actualiserListe();
            etMessage.setText("");
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    private void actualiserListe() {
        adapter.changeCursor(db.messageDAO().afficherMessages(idConversation, monEmail, interlocuteur));
    }

    @Override
    protected void onDestroy() {
        if (adapter != null) adapter.changeCursor(null);
        if (db != null) db.close();
        super.onDestroy();
    }
}
