// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;

// F8 - Historique des annonces consultées (table "historique") : choix multiple, suppression partielle ou totale
public class HistoriqueActivity extends AppCompatActivity {

    private AppDataBase db;
    private SimpleCursorAdapter adapter;
    private ListView lvHistorique;
    private TextView tvVide;
    private String emailClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();
        emailClient = Session.utilisateurCourant.email;
        lvHistorique = findViewById(R.id.lvHistorique);
        tvVide = findViewById(R.id.tvVide);
        Button btnSupprimerSelection = findViewById(R.id.btnSupprimerSelection);
        Button btnVider = findViewById(R.id.btnVider);
        Button btnRetour = findViewById(R.id.btnRetour);

        // SimpleCursorAdapter avec le layout à cases à cocher
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_multiple_choice,
                db.historiqueDAO().afficherHistorique(emailClient),
                new String[]{"libelle"},
                new int[]{android.R.id.text1}, 0);
        lvHistorique.setAdapter(adapter);
        lvHistorique.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        actualiserListe();

        btnSupprimerSelection.setOnClickListener(v -> {
            // Récupérer les positions cochées, puis l'id (_id) de chaque ligne
            SparseBooleanArray cochees = lvHistorique.getCheckedItemPositions();
            ArrayList<Long> ids = new ArrayList<>();
            for (int i = 0; i < adapter.getCount(); i++) {
                if (cochees.get(i)) {
                    ids.add(adapter.getItemId(i));
                }
            }
            if (ids.isEmpty()) {
                Toast.makeText(this, "Cochez au moins une annonce", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Supprimer la sélection")
                    .setMessage("Supprimer " + ids.size() + " annonce(s) de l'historique ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        for (long id : ids) {
                            // @Delete : Room identifie la ligne par sa clé primaire
                            Historique h = db.historiqueDAO().getHistorique(id);
                            if (h != null) {
                                db.historiqueDAO().supprimerHistorique(h);
                            }
                        }
                        actualiserListe();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        btnVider.setOnClickListener(v -> {
            if (adapter.getCount() == 0) {
                Toast.makeText(this, "L'historique est déjà vide", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Vider l'historique")
                    .setMessage("Supprimer tout l'historique ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        db.historiqueDAO().viderHistorique(emailClient);
                        actualiserListe();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    // Nouveau SELECT, remplacement du Cursor et décochage de toutes les lignes
    private void actualiserListe() {
        adapter.changeCursor(db.historiqueDAO().afficherHistorique(emailClient));
        lvHistorique.clearChoices();
        tvVide.setVisibility(adapter.getCount() == 0 ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        if (adapter != null) adapter.changeCursor(null);
        if (db != null) db.close();
        super.onDestroy();
    }
}
