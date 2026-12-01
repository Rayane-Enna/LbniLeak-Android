// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// F8 - Historique des annonces consultées (choix multiple, suppression partielle ou totale)
public class HistoriqueActivity extends AppCompatActivity {

    private ArrayList<Service> historique;
    private final ArrayList<String> titres = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private ListView lvHistorique;
    private TextView tvVide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        lvHistorique = findViewById(R.id.lvHistorique);
        tvVide = findViewById(R.id.tvVide);
        Button btnSupprimerSelection = findViewById(R.id.btnSupprimerSelection);
        Button btnVider = findViewById(R.id.btnVider);
        Button btnRetour = findViewById(R.id.btnRetour);

        historique = DonneesFictives.historiqueDe(DonneesFictives.utilisateurCourant.email);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_multiple_choice, titres);
        lvHistorique.setAdapter(adapter);
        lvHistorique.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        rafraichir();

        btnSupprimerSelection.setOnClickListener(v -> {
            // Récupérer les positions cochées
            SparseBooleanArray cochees = lvHistorique.getCheckedItemPositions();
            ArrayList<Integer> aSupprimer = new ArrayList<>();
            for (int i = 0; i < historique.size(); i++) {
                if (cochees.get(i)) {
                    aSupprimer.add(i);
                }
            }
            if (aSupprimer.isEmpty()) {
                Toast.makeText(this, "Cochez au moins une annonce", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Supprimer la sélection")
                    .setMessage("Supprimer " + aSupprimer.size() + " annonce(s) de l'historique ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        // On supprime de la fin vers le début pour ne pas décaler les positions
                        for (int k = aSupprimer.size() - 1; k >= 0; k--) {
                            historique.remove((int) aSupprimer.get(k));
                        }
                        rafraichir();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        btnVider.setOnClickListener(v -> {
            if (historique.isEmpty()) {
                Toast.makeText(this, "L'historique est déjà vide", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Vider l'historique")
                    .setMessage("Supprimer tout l'historique ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        historique.clear();
                        rafraichir();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    // Reconstruit la liste affichée et décoche tout
    private void rafraichir() {
        titres.clear();
        for (Service s : historique) {
            titres.add(s.titre + " — " + s.entreprise);
        }
        lvHistorique.clearChoices();
        adapter.notifyDataSetChanged();
        tvVide.setVisibility(titres.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
