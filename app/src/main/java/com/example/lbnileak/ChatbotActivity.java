// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;

// F6 - Assistant : recommandation de services selon catégorie, ville et qualité
public class ChatbotActivity extends AppCompatActivity {

    private AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);
        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();

        Spinner spCategorie = findViewById(R.id.spCategorie);
        Spinner spVille = findViewById(R.id.spVille);
        Spinner spQualite = findViewById(R.id.spQualite);
        Button btnDemander = findViewById(R.id.btnDemander);
        Button btnRetour = findViewById(R.id.btnRetour);
        ListView lvEchanges = findViewById(R.id.lvEchanges);

        // Spinners : la première entrée "Toutes" signifie "pas de filtre"
        remplirSpinner(spCategorie, Session.CATEGORIES, "Toutes les catégories");
        remplirSpinner(spVille, Session.VILLES, "Toutes les villes");
        remplirSpinner(spQualite, Session.QUALITES, "Toutes les qualités");

        ArrayList<String> echanges = new ArrayList<>();
        echanges.add("🤖 Bonjour ! Choisissez une catégorie, une ville et une qualité, puis demandez une recommandation.");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, echanges);
        lvEchanges.setAdapter(adapter);

        btnDemander.setOnClickListener(v -> {
            String categorie = spCategorie.getSelectedItemPosition() == 0 ? null : (String) spCategorie.getSelectedItem();
            String ville = spVille.getSelectedItemPosition() == 0 ? null : (String) spVille.getSelectedItem();
            String qualite = spQualite.getSelectedItemPosition() == 0 ? null : (String) spQualite.getSelectedItem();

            echanges.add("🙋 " + (categorie == null ? "Tous services" : categorie)
                    + " / " + (ville == null ? "toutes villes" : ville)
                    + " / " + (qualite == null ? "toutes qualités" : qualite));

            StringBuilder reponse = new StringBuilder();
            int nb = 0;
            for (Service s : db.serviceDAO().getServices()) {
                if ((categorie == null || s.categorie.equals(categorie))
                        && (ville == null || s.ville.equals(ville))
                        && (qualite == null || s.qualite.equals(qualite))) {
                    reponse.append("\n• ").append(s.titre).append(" (")
                            .append(s.entreprise).append(", ").append(s.ville).append(")");
                    nb++;
                }
            }
            if (nb == 0) {
                echanges.add("🤖 Désolé, aucun service ne correspond. Essayez d'autres critères.");
            } else {
                echanges.add("🤖 J'ai trouvé " + nb + " service(s) :" + reponse);
            }
            adapter.notifyDataSetChanged();
            lvEchanges.setSelection(echanges.size() - 1);
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    private void remplirSpinner(Spinner spinner, String[] valeurs, String premier) {
        ArrayList<String> liste = new ArrayList<>();
        liste.add(premier);
        for (String s : valeurs) {
            liste.add(s);
        }
        ArrayAdapter<String> a = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, liste);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(a);
    }

    @Override
    protected void onDestroy() {
        if (db != null) db.close();
        super.onDestroy();
    }
}
