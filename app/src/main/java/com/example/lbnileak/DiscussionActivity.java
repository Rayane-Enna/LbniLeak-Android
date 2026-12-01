// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// F4 - Discussion directe client / entreprise
public class DiscussionActivity extends AppCompatActivity {

    private final ArrayList<String> affichage = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discussion);

        // Données reçues
        String interlocuteur = getIntent().getStringExtra("INTERLOCUTEUR");
        String titre = getIntent().getStringExtra("TITRE");
        int index = getIntent().getIntExtra("INDEX", -1);

        TextView tvInterlocuteur = findViewById(R.id.tvInterlocuteur);
        TextView tvAnnonce = findViewById(R.id.tvAnnonce);
        ListView lvMessages = findViewById(R.id.lvMessages);
        EditText etMessage = findViewById(R.id.etMessage);
        Button btnEnvoyer = findViewById(R.id.btnEnvoyer);
        Button btnRetour = findViewById(R.id.btnRetour);

        tvInterlocuteur.setText(interlocuteur);
        tvAnnonce.setText("Annonce : " + titre);

        if (index < 0 || index >= DonneesFictives.conversations.size()) {
            Toast.makeText(this, "Conversation introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        Conversation conversation = DonneesFictives.conversations.get(index);
        String monEmail = DonneesFictives.utilisateurCourant.email;

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, affichage);
        lvMessages.setAdapter(adapter);
        rafraichir(conversation, monEmail, interlocuteur);
        adapter.notifyDataSetChanged();

        btnEnvoyer.setOnClickListener(v -> {
            String texte = etMessage.getText().toString().trim();
            if (texte.isEmpty()) {
                Toast.makeText(this, "Le message est vide", Toast.LENGTH_SHORT).show();
                return;
            }
            // Le message est ajouté à la conversation partagée, puis l'affichage est actualisé
            conversation.messages.add(new Message(monEmail, texte));
            rafraichir(conversation, monEmail, interlocuteur);
            adapter.notifyDataSetChanged();
            etMessage.setText("");
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    private void rafraichir(Conversation c, String monEmail, String interlocuteur) {
        affichage.clear();
        for (Message m : c.messages) {
            String auteur = m.emailAuteur.equals(monEmail) ? "Moi" : interlocuteur;
            affichage.add(auteur + " : " + m.texte);
        }
    }
}
