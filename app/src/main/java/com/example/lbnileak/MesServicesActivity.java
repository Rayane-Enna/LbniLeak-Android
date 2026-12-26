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
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

// F9 - Services de l'entreprise lus avec le DAO Room (Cursor + SimpleCursorAdapter),
// PopupMenu (Modifier / Supprimer) et menu d'options (Ajouter)
public class MesServicesActivity extends AppCompatActivity {

    private AppDataBase db;
    private SimpleCursorAdapter adapter;
    private TextView tvAucun;
    private String emailEntreprise;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mes_services);

        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();
        emailEntreprise = Session.utilisateurCourant.email;
        String entreprise = getIntent().getStringExtra("ENTREPRISE");
        TextView tvTitre = findViewById(R.id.tvTitreServices);
        tvAucun = findViewById(R.id.tvAucun);
        ListView lvMesServices = findViewById(R.id.lvMesServices);
        Button btnRetour = findViewById(R.id.btnRetour);

        tvTitre.setText("Services de " + entreprise);

        // Colonnes "titre" et "details" du Cursor -> lignes 1 et 2 de simple_list_item_2
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2,
                db.serviceDAO().afficherServicesEntreprise(emailEntreprise),
                new String[]{"titre", "details"},
                new int[]{android.R.id.text1, android.R.id.text2}, 0);
        lvMesServices.setAdapter(adapter);

        // Un clic ouvre un PopupMenu ; id = _id du service dans la base
        lvMesServices.setOnItemClickListener((parent, view, position, id) -> {
            PopupMenu popup = new PopupMenu(MesServicesActivity.this, view);
            popup.getMenuInflater().inflate(R.menu.menu_popup_service, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int idMenu = item.getItemId();
                if (idMenu == R.id.popup_modifier) {
                    Intent intent = new Intent(MesServicesActivity.this, FormulaireServiceActivity.class);
                    intent.putExtra("MODE", "modification");
                    intent.putExtra("ID", id);
                    startActivity(intent);
                    return true;
                } else if (idMenu == R.id.popup_supprimer) {
                    confirmerSuppression(id);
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
        // Retour du formulaire : la liste est relue dans la base
        actualiserListe();
    }

    private void actualiserListe() {
        adapter.changeCursor(db.serviceDAO().afficherServicesEntreprise(emailEntreprise));
        tvAucun.setVisibility(adapter.getCount() == 0 ? View.VISIBLE : View.GONE);
    }

    private void confirmerSuppression(long id) {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer le service")
                .setMessage("Voulez-vous vraiment supprimer ce service ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    // @Delete : on récupère l'objet puis Room le supprime par sa clé primaire
                    Service s = db.serviceDAO().getService(id);
                    boolean ok = false;
                    if (s != null) {
                        db.historiqueDAO().supprimerPourService(id);
                        ok = db.serviceDAO().supprimerService(s) > 0;
                    }
                    Toast.makeText(this, ok ? "Service supprimé" : "Échec de la suppression",
                            Toast.LENGTH_SHORT).show();
                    actualiserListe();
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

    @Override
    protected void onDestroy() {
        if (adapter != null) adapter.changeCursor(null);
        if (db != null) db.close();
        super.onDestroy();
    }
}
