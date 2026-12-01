// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// F4 - Liste des conversations de l'utilisateur connecté (client ou entreprise)
public class MessagesActivity extends AppCompatActivity {

    private final ArrayList<Conversation> conversations = new ArrayList<>();
    private final ArrayList<String[]> lignes = new ArrayList<>();
    private ListeDeuxLignesAdapter adapter;
    private TextView tvAucune;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messages);

        tvAucune = findViewById(R.id.tvAucune);
        ListView lvConversations = findViewById(R.id.lvConversations);
        Button btnRetour = findViewById(R.id.btnRetour);

        adapter = new ListeDeuxLignesAdapter(this, lignes);
        lvConversations.setAdapter(adapter);

        lvConversations.setOnItemClickListener((parent, view, position, id) -> {
            Conversation c = conversations.get(position);
            Intent intent = new Intent(MessagesActivity.this, DiscussionActivity.class);
            intent.putExtra("INTERLOCUTEUR", nomInterlocuteur(c));
            intent.putExtra("TITRE", c.titreAnnonce);
            intent.putExtra("INDEX", DonneesFictives.conversations.indexOf(c));
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Actualise la liste (dernier message de chaque conversation)
        conversations.clear();
        lignes.clear();
        conversations.addAll(DonneesFictives.conversationsDe(DonneesFictives.utilisateurCourant));
        for (Conversation c : conversations) {
            String dernier = c.messages.isEmpty() ? "(aucun message)"
                    : c.messages.get(c.messages.size() - 1).texte;
            lignes.add(new String[]{nomInterlocuteur(c), c.titreAnnonce + " — " + dernier});
        }
        adapter.notifyDataSetChanged();
        tvAucune.setVisibility(conversations.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private String nomInterlocuteur(Conversation c) {
        if (DonneesFictives.utilisateurCourant.type.equals(DonneesFictives.CLIENT)) {
            return c.nomEntreprise;
        }
        return c.nomClient;
    }
}
