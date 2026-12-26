// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

// Utilisateur connecté (session en mémoire) et listes fixes de l'application.
// Les données (comptes, services, historique, messages) sont stockées dans SQLite avec Room : voir AppDataBase et les DAO.
public class Session {

    public static final String CLIENT = "CLIENT";
    public static final String ENTREPRISE = "ENTREPRISE";

    public static final String[] CATEGORIES = {
            "Plomberie", "Électricité", "Matériaux", "Peinture",
            "Carrelage", "Menuiserie aluminium", "Équipe chantier", "Climatisation"};
    public static final String[] VILLES = {
            "Casablanca", "Rabat", "Marrakech", "Tanger", "Fès", "Agadir", "Meknès", "Oujda"};
    public static final String[] QUALITES = {"Économique", "Standard", "Premium"};

    // Utilisateur connecté (null = visiteur)
    public static Utilisateur utilisateurCourant;

    // La base stocke le NOM de l'image (ex. "chantier1") ; on retrouve ici l'image correspondante
    private static final String[] NOMS_IMAGES = {"bloc1", "bloc2", "bloc3",
            "chantier1", "chantier2", "chantier3", "chantier4", "chantier5"};
    private static final int[] IMAGES = {R.drawable.bloc1, R.drawable.bloc2, R.drawable.bloc3,
            R.drawable.chantier1, R.drawable.chantier2, R.drawable.chantier3,
            R.drawable.chantier4, R.drawable.chantier5};

    public static int imageDe(String nom) {
        for (int i = 0; i < NOMS_IMAGES.length; i++) {
            if (NOMS_IMAGES[i].equals(nom)) {
                return IMAGES[i];
            }
        }
        return R.drawable.bloc2;
    }
}
