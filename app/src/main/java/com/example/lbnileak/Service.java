// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

// Annonce de service BTP publiée par une entreprise
public class Service {
    public int id;
    public String titre;
    public String entreprise;
    public String emailEntreprise;
    public String categorie;
    public String qualite;
    public String ville;
    public String adresse;
    public int prixMin;
    public int prixMax;
    public String description;
    public String telephone;
    public String email;
    public int image;

    public Service(int id, String titre, String entreprise, String emailEntreprise,
                   String categorie, String qualite, String ville, String adresse,
                   int prixMin, int prixMax, String description,
                   String telephone, String email, int image) {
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
        this.email = email;
        this.image = image;
    }

    public String getPrix() {
        return prixMin + " — " + prixMax + " MAD";
    }
}
