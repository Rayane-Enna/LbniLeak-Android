// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// F4 - Liste des conversations de l'utilisateur connecté, lues dans SQLite (SimpleCursorAdapter)
public class MessagesActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private SimpleCursorAdapter adapter;
    private TextView tvAucune;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messages);

        db = new DatabaseHelper(this);
        tvAucune = findViewById(R.id.tvAucune);
        ListView lvConversations = findViewById(R.id.lvConversations);
        Button btnRetour = findViewById(R.id.btnRetour);

        // Colonnes du Cursor -> TextView de simple_list_item_2
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2,
                db.conversationsDe(Session.utilisateurCourant),
                new String[]{"interlocuteur", "titre_annonce"},
                new int[]{android.R.id.text1, android.R.id.text2}, 0);
        lvConversations.setAdapter(adapter);

        // id = colonne _id du Cursor = id de la conversation
        lvConversations.setOnItemClickListener((parent, view, position, id) -> {
            Cursor c = (Cursor) parent.getItemAtPosition(position);
            Intent intent = new Intent(MessagesActivity.this, DiscussionActivity.class);
            intent.putExtra("ID_CONVERSATION", id);
            intent.putExtra("INTERLOCUTEUR", c.getString(c.getColumnIndexOrThrow("interlocuteur")));
            intent.putExtra("TITRE", c.getString(c.getColumnIndexOrThrow("titre_annonce")));
            startActivity(intent);
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualiserListe();
    }

    // Nouveau SELECT puis remplacement du Cursor
    private void actualiserListe() {
        adapter.changeCursor(db.conversationsDe(Session.utilisateurCourant));
        tvAucune.setVisibility(adapter.getCount() == 0 ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        if (adapter != null) adapter.changeCursor(null);
        if (db != null) db.close();
        super.onDestroy();
    }
}
