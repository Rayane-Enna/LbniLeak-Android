// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// F5 - Galerie des réalisations (accessible à tous, données reprises du site)
public class GalerieActivity extends AppCompatActivity {

    // titre, catégorie, année
    private final String[][] photos = {
            {"Rénovation villa — Marrakech", "Maçonnerie", "2024"},
            {"Installation électrique — Rabat", "Électricité", "2024"},
            {"Plomberie immeuble — Casablanca", "Plomberie", "2023"},
            {"Menuiserie bureau — Fès", "Menuiserie", "2023"},
            {"Carrelage appartement — Tanger", "Finition", "2024"},
            {"Peinture villa — Agadir", "Peinture", "2024"}
    };
    private final int[] images = {R.drawable.chantier1, R.drawable.chantier2, R.drawable.chantier3,
            R.drawable.chantier4, R.drawable.chantier5, R.drawable.bloc3};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galerie);

        ListView lvGalerie = findViewById(R.id.lvGalerie);
        Button btnRetour = findViewById(R.id.btnRetour);

        ArrayList<String[]> liste = new ArrayList<>();
        for (String[] p : photos) {
            liste.add(p);
        }
        lvGalerie.setAdapter(new GalerieAdapter(this, liste));

        // La sélection d'une réalisation affiche son détail (photo, catégorie, année)
        lvGalerie.setOnItemClickListener((parent, view, position, id) -> {
            ImageView photo = new ImageView(this);
            photo.setImageResource(images[position]);
            photo.setAdjustViewBounds(true);
            photo.setPadding(24, 24, 24, 0);
            new AlertDialog.Builder(this)
                    .setTitle(photos[position][0])
                    .setMessage(photos[position][1] + "\nAnnée : " + photos[position][2])
                    .setView(photo)
                    .setPositiveButton("Fermer ×", null)
                    .show();
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    // Adaptateur personnalisé : une carte image par réalisation
    private class GalerieAdapter extends ArrayAdapter<String[]> {

        GalerieAdapter(Context context, ArrayList<String[]> liste) {
            super(context, 0, liste);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View vue = convertView;
            if (vue == null) {
                vue = LayoutInflater.from(getContext()).inflate(R.layout.item_galerie, parent, false);
            }
            String[] p = getItem(position);
            ((ImageView) vue.findViewById(R.id.ivGalerie)).setImageResource(images[position]);
            ((TextView) vue.findViewById(R.id.tvGalerieCategorie)).setText(p[1].toUpperCase());
            ((TextView) vue.findViewById(R.id.tvGalerieTitre)).setText(p[0]);
            return vue;
        }
    }
}
