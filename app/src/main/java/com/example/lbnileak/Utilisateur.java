// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity Room : table "utilisateur" (comptes CLIENT ou ENTREPRISE)
@Entity(tableName = "utilisateur")
public class Utilisateur {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String email;
    @ColumnInfo(name = "mot_de_passe")
    public String motDePasse;
    public String type;
    public String nom;        // nom du client ou nom de l'entreprise
    public String telephone;
    public String ville;
    public String secteur;    // entreprise seulement
    public String rc;         // entreprise seulement
    public String annee;      // entreprise seulement

    public Utilisateur(String email, String motDePasse, String type, String nom,
                       String telephone, String ville) {
        this.email = email;
        this.motDePasse = motDePasse;
        this.type = type;
        this.nom = nom;
        this.telephone = telephone;
        this.ville = ville;
        this.secteur = "";
        this.rc = "";
        this.annee = "";
    }
}
