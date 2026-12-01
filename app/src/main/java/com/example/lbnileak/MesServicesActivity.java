// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// F9 - Services de l'entreprise : liste, PopupMenu (Modifier / Supprimer), menu d'options (Ajouter)
public class MesServicesActivity extends AppCompatActivity {

    private final ArrayList<Service> mesServices = new ArrayList<>();
    private ServiceAdapter adapter;
    private TextView tvAucun;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mes_services);

        String entreprise = getIntent().getStringExtra("ENTREPRISE");
        TextView tvTitre = findViewById(R.id.tvTitreServices);
        tvAucun = findViewById(R.id.tvAucun);
        ListView lvMesServices = findViewById(R.id.lvMesServices);
        Button btnRetour = findViewById(R.id.btnRetour);

        tvTitre.setText("Services de " + entreprise);
        adapter = new ServiceAdapter(this, mesServices);
        lvMesServices.setAdapter(adapter);

        // Un clic sur un service ouvre un PopupMenu ancré sur l'élément
        lvMesServices.setOnItemClickListener((parent, view, position, id) -> {
            Service s = mesServices.get(position);
            PopupMenu popup = new PopupMenu(MesServicesActivity.this, view);
            popup.getMenuInflater().inflate(R.menu.menu_popup_service, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int idMenu = item.getItemId();
                if (idMenu == R.id.popup_modifier) {
                    Intent intent = new Intent(MesServicesActivity.this, FormulaireServiceActivity.class);
                    intent.putExtra("MODE", "modification");
                    intent.putExtra("ID", s.id);
                    startActivity(intent);
                    return true;
                } else if (idMenu == R.id.popup_supprimer) {
                    confirmerSuppression(s);
                    return true;
                }
                return false;
            });
            popup.show();
        });

        btnRetour.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        rafraichir();
    }

    // Actualise la liste après chaque ajout, modification ou suppression
    private void rafraichir() {
        mesServices.clear();
        String monEmail = DonneesFictives.utilisateurCourant.email;
        for (Service s : DonneesFictives.services) {
            if (s.emailEntreprise.equals(monEmail)) {
                mesServices.add(s);
            }
        }
        adapter.notifyDataSetChanged();
        tvAucun.setVisibility(mesServices.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void confirmerSuppression(Service s) {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer le service")
                .setMessage("Supprimer « " + s.titre + " » ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    DonneesFictives.services.remove(s);
                    rafraichir();
                })
                .setNegativeButton("Non", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_mes_services, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_ajouter) {
            Intent intent = new Intent(this, FormulaireServiceActivity.class);
            intent.putExtra("MODE", "ajout");
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
