// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

// Compte utilisateur : type "CLIENT" ou "ENTREPRISE"
public class Utilisateur {
    public String email;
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
