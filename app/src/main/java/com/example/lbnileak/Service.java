// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity Room : table "service" (annonce de service BTP publiée par une entreprise)
@Entity(tableName = "service")
public class Service {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String titre;
    public String entreprise;
    @ColumnInfo(name = "email_entreprise")
    public String emailEntreprise;
    public String categorie;
    public String qualite;
    public String ville;
    public String adresse;
    @ColumnInfo(name = "prix_min")
    public int prixMin;
    @ColumnInfo(name = "prix_max")
    public int prixMax;
    public String description;
    public String telephone;
    public String image;   // nom de l'image, ex. "chantier1"

    public Service(long id, String titre, String entreprise, String emailEntreprise,
                   String categorie, String qualite, String ville, String adresse,
                   int prixMin, int prixMax, String description,
                   String telephone, String image) {
        this.id = id;
        this.titre = titre;
        this.entreprise = entreprise;
        this.emailEntreprise = emailEntreprise;
        this.categorie = categorie;
        this.qualite = qualite;
        this.ville = ville;
        this.adresse = adresse;
        this.prixMin = prixMin;
        this.prixMax = prixMax;
        this.description = description;
        this.telephone = telephone;
        this.image = image;
    }

    public String getPrix() {
        return prixMin + " — " + prixMax + " MAD";
    }
}
