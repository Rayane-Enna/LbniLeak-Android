// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

// ArrayAdapter qui affiche deux lignes (simple_list_item_2) : titre + détail.
// Comme dans le cours, on redéfinit getView (sans appeler super.getView).
public class ListeDeuxLignesAdapter extends ArrayAdapter<String[]> {

    public ListeDeuxLignesAdapter(Context context, List<String[]> lignes) {
        super(context, android.R.layout.simple_list_item_2, lignes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View vue = convertView;
        if (vue == null) {
            vue = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
        }
        String[] ligne = getItem(position);
        TextView t1 = vue.findViewById(android.R.id.text1);
        TextView t2 = vue.findViewById(android.R.id.text2);
        t1.setText(ligne[0]);
        t2.setText(ligne[1]);
        return vue;
    }
}
