// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;

// F2 - Page d'accueil PUBLIQUE (visible sans connexion) : héros, blocs, liste des annonces, recherche
public class AccueilActivity extends AppCompatActivity {

    private final ArrayList<Service> affiches = new ArrayList<>();
    private ServiceAdapter adapter;
    private TextView tvAucun;
    private TextView tvBienvenue;
    private EditText etRecherche;
    private LinearLayout llServices;
    private ScrollView scrollAccueil;
    private AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);
        db = Room.databaseBuilder(this, AppDataBase.class, AppDataBase.NOM_FICHIER)
                .allowMainThreadQueries().build();
        DonneesInitiales.remplir(db); // remplit la base au premier lancement

        scrollAccueil = findViewById(R.id.scrollAccueil);
        llServices = findViewById(R.id.llServices);
        tvBienvenue = findViewById(R.id.tvBienvenue);
        etRecherche = findViewById(R.id.etRecherche);
        Button btnRechercher = findViewById(R.id.btnRechercher);
        Button btnExplorer = findViewById(R.id.btnExplorer);
        tvAucun = findViewById(R.id.tvAucun);

        adapter = new ServiceAdapter(this, affiches);
        filtrer("");

        btnRechercher.setOnClickListener(v -> {
            filtrer(etRecherche.getText().toString().trim());
            allerAuxServices();
        });

        btnExplorer.setOnClickListener(v -> allerAuxServices());
    }

    // Fait défiler la page jusqu'à la liste des services
    private void allerAuxServices() {
        scrollAccueil.post(() -> scrollAccueil.smoothScrollTo(0, llServices.getTop()));
    }

    // Ouvre le détail d'une annonce
    private void ouvrirDetail(Service s) {
        Intent intent = new Intent(AccueilActivity.this, DetailServiceActivity.class);
        intent.putExtra("ID", s.id);
        intent.putExtra("TITRE", s.titre);
        intent.putExtra("ENTREPRISE", s.entreprise);
        intent.putExtra("CATEGORIE", s.categorie);
        intent.putExtra("QUALITE", s.qualite);
        intent.putExtra("VILLE", s.ville);
        intent.putExtra("ADRESSE", s.adresse);
        intent.putExtra("PRIX", s.getPrix());
        intent.putExtra("DESCRIPTION", s.description);
        intent.putExtra("TELEPHONE", s.telephone);
        intent.putExtra("EMAIL", s.emailEntreprise);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // La liste, le message de bienvenue et le menu dépendent de la connexion
        filtrer(etRecherche.getText().toString().trim());
        Utilisateur u = Session.utilisateurCourant;
        if (u == null) {
            tvBienvenue.setText("Visiteur — connectez-vous via le menu");
        } else {
            tvBienvenue.setText("Bienvenue, " + u.nom + " (" + u.type.toLowerCase() + ")");
        }
        invalidateOptionsMenu();
    }

    // Reconstruit la liste selon le texte recherché puis actualise l'affichage
    private void filtrer(String texte) {
        // Lecture des services avec le DAO Room (filtrés par le texte recherché)
        affiches.clear();
        if (texte.isEmpty()) {
            affiches.addAll(db.serviceDAO().getServices());
        } else {
            affiches.addAll(db.serviceDAO().rechercherServices("%" + texte + "%"));
        }
        // Reconstruit les cartes : chaque carte est fournie par l'adaptateur (getView)
        llServices.removeAllViews();
        for (int i = 0; i < affiches.size(); i++) {
            Service s = affiches.get(i);
            View carte = adapter.getView(i, null, llServices);
            carte.setOnClickListener(v -> ouvrirDetail(s));
            llServices.addView(carte);
        }
        tvAucun.setVisibility(affiches.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_accueil, menu);
        return true;
    }

    // Les entrées du menu changent selon que l'utilisateur est connecté ou non
    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        boolean connecte = Session.utilisateurCourant != null;
        menu.findItem(R.id.menu_connexion).setVisible(!connecte);
        menu.findItem(R.id.menu_profil).setVisible(connecte);
        menu.findItem(R.id.menu_messages).setVisible(connecte);
        menu.findItem(R.id.menu_deconnexion).setVisible(connecte);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_connexion) {
            startActivity(new Intent(this, LoginActivity.class));
            return true;
        } else if (id == R.id.menu_profil) {
            Intent intent = new Intent(this, ProfilActivity.class);
            intent.putExtra("EMAIL", Session.utilisateurCourant.email);
            intent.putExtra("TYPE", Session.utilisateurCourant.type);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_messages) {
            Intent intent = new Intent(this, MessagesActivity.class);
            intent.putExtra("TYPE", Session.utilisateurCourant.type);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_galerie) {
            startActivity(new Intent(this, GalerieActivity.class));
            return true;
        } else if (id == R.id.menu_assistant) {
            startActivity(new Intent(this, ChatbotActivity.class));
            return true;
        } else if (id == R.id.menu_deconnexion) {
            confirmerDeconnexion();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void confirmerDeconnexion() {
        new AlertDialog.Builder(this)
                .setTitle("Déconnexion")
                .setMessage("Voulez-vous vraiment vous déconnecter ?")
                .setPositiveButton("Oui", (DialogInterface dialog, int which) -> {
                    Session.utilisateurCourant = null;
                    tvBienvenue.setText("Visiteur — connectez-vous via le menu");
                    invalidateOptionsMenu();
                })
                .setNegativeButton("Non", null)
                .show();
    }

    @Override
    protected void onDestroy() {
        if (db != null) db.close();
        super.onDestroy();
    }
}
