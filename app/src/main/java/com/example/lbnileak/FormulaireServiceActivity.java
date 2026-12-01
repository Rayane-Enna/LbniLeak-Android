// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

// F9 - Formulaire d'ajout / modification d'un service (Spinner + RadioButton)
public class FormulaireServiceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulaire_service);

        String mode = getIntent().getStringExtra("MODE");
        int idService = getIntent().getIntExtra("ID", -1);
        boolean modification = "modification".equals(mode);
        Service existant = modification ? DonneesFictives.trouverService(idService) : null;

        TextView tvTitreForm = findViewById(R.id.tvTitreForm);
        EditText etTitre = findViewById(R.id.etTitre);
        Spinner spCategorie = findViewById(R.id.spCategorie);
        RadioGroup rgQualite = findViewById(R.id.rgQualite);
        EditText etVille = findViewById(R.id.etVille);
        EditText etAdresse = findViewById(R.id.etAdresse);
        EditText etPrixMin = findViewById(R.id.etPrixMin);
        EditText etPrixMax = findViewById(R.id.etPrixMax);
        EditText etDescription = findViewById(R.id.etDescription);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);
        Button btnRetour = findViewById(R.id.btnRetour);

        ArrayAdapter<String> adapterCat = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, DonneesFictives.CATEGORIES);
        adapterCat.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(adapterCat);

        // En mode modification, on pré-remplit le formulaire
        if (existant != null) {
            tvTitreForm.setText("Modifier le service");
            etTitre.setText(existant.titre);
            for (int i = 0; i < DonneesFictives.CATEGORIES.length; i++) {
                if (DonneesFictives.CATEGORIES[i].equals(existant.categorie)) {
                    spCategorie.setSelection(i);
                }
            }
            if (existant.qualite.equals("Économique")) {
                rgQualite.check(R.id.rbEconomique);
            } else if (existant.qualite.equals("Premium")) {
                rgQualite.check(R.id.rbPremium);
            } else {
                rgQualite.check(R.id.rbStandard);
            }
            etVille.setText(existant.ville);
            etAdresse.setText(existant.adresse);
            etPrixMin.setText(String.valueOf(existant.prixMin));
            etPrixMax.setText(String.valueOf(existant.prixMax));
            etDescription.setText(existant.description);
        }

        btnRetour.setOnClickListener(v -> finish());

        btnEnregistrer.setOnClickListener(v -> {
            String titre = etTitre.getText().toString().trim();
            String ville = etVille.getText().toString().trim();
            String adresse = etAdresse.getText().toString().trim();
            String sMin = etPrixMin.getText().toString().trim();
            String sMax = etPrixMax.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            // Validation des saisies
            if (titre.isEmpty() || ville.isEmpty() || sMin.isEmpty() || sMax.isEmpty()) {
                Toast.makeText(this, "Titre, ville et prix sont obligatoires", Toast.LENGTH_SHORT).show();
                return;
            }
            int pmin;
            int pmax;
            try {
                pmin = Integer.parseInt(sMin);
                pmax = Integer.parseInt(sMax);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Prix invalide", Toast.LENGTH_SHORT).show();
                return;
            }
            if (pmin > pmax) {
                Toast.makeText(this, "Le prix minimum doit être inférieur au prix maximum", Toast.LENGTH_SHORT).show();
                return;
            }

            String categorie = (String) spCategorie.getSelectedItem();
            String qualite;
            int choix = rgQualite.getCheckedRadioButtonId();
            if (choix == R.id.rbEconomique) {
                qualite = "Économique";
            } else if (choix == R.id.rbPremium) {
                qualite = "Premium";
            } else {
                qualite = "Standard";
            }

            new AlertDialog.Builder(this)
                    .setTitle("Confirmation")
                    .setMessage("Enregistrer ce service ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        if (existant != null) {
                            existant.titre = titre;
                            existant.categorie = categorie;
                            existant.qualite = qualite;
                            existant.ville = ville;
                            existant.adresse = adresse;
                            existant.prixMin = pmin;
                            existant.prixMax = pmax;
                            existant.description = description;
                        } else {
                            Utilisateur u = DonneesFictives.utilisateurCourant;
                            DonneesFictives.services.add(new Service(DonneesFictives.nouvelId(), titre,
                                    u.nom, u.email, categorie, qualite, ville, adresse, pmin, pmax,
                                    description, u.telephone, u.email, R.drawable.bloc2));
                        }
                        Toast.makeText(this, "Service enregistré", Toast.LENGTH_SHORT).show();
                        finish(); // retour à MesServicesActivity, qui actualise sa liste dans onResume
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });
    }
}
