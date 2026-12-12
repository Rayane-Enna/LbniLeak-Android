// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

// Adaptateur personnalisé : affiche chaque annonce sous forme de carte (item_service.xml)
public class ServiceAdapter extends ArrayAdapter<Service> {

    public ServiceAdapter(Context context, List<Service> services) {
        super(context, 0, services);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View vue = convertView;
        if (vue == null) {
            vue = LayoutInflater.from(getContext()).inflate(R.layout.item_service, parent, false);
        }
        Service s = getItem(position);
        ImageView ivCarte = vue.findViewById(R.id.ivCarte);
        TextView tvCategorie = vue.findViewById(R.id.tvCarteCategorie);
        TextView tvQualite = vue.findViewById(R.id.tvCarteQualite);
        TextView tvTitre = vue.findViewById(R.id.tvCarteTitre);
        TextView tvEntreprise = vue.findViewById(R.id.tvCarteEntreprise);
        TextView tvVille = vue.findViewById(R.id.tvCarteVille);
        TextView tvPrix = vue.findViewById(R.id.tvCartePrix);

        ivCarte.setImageResource(Session.imageDe(s.image));
        tvCategorie.setText(s.categorie.toUpperCase());
        tvQualite.setText(s.qualite);
        // Couleur de la qualité comme sur le site
        if (s.qualite.equals("Premium")) {
            tvQualite.setTextColor(Color.parseColor("#FBBF24"));
        } else if (s.qualite.equals("Économique")) {
            tvQualite.setTextColor(Color.parseColor("#4ADE80"));
        } else {
            tvQualite.setTextColor(Color.parseColor("#94A3B8"));
        }
        tvTitre.setText(s.titre);
        tvEntreprise.setText("🏗️ " + s.entreprise);
        tvVille.setText("📍 " + s.ville);
        tvPrix.setText(s.getPrix());
        return vue;
    }
}
