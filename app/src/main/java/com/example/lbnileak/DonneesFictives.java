// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import java.util.ArrayList;
import java.util.HashMap;

// Données fictives partagées entre les activités (à remplacer par SQLite / API REST aux étapes suivantes)
public class DonneesFictives {

    public static final String CLIENT = "CLIENT";
    public static final String ENTREPRISE = "ENTREPRISE";

    public static final String[] CATEGORIES = {
            "Plomberie", "Électricité", "Matériaux", "Peinture",
            "Carrelage", "Menuiserie aluminium", "Équipe chantier", "Climatisation"};
    public static final String[] VILLES = {
            "Casablanca", "Rabat", "Marrakech", "Tanger", "Fès", "Agadir", "Meknès", "Oujda"};
    public static final String[] QUALITES = {"Économique", "Standard", "Premium"};

    public static Utilisateur utilisateurCourant;
    public static ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
    public static ArrayList<Service> services = new ArrayList<>();
    public static ArrayList<Conversation> conversations = new ArrayList<>();
    // Historique : email du client -> annonces visitées
    public static HashMap<String, ArrayList<Service>> historiques = new HashMap<>();
    private static int prochainId = 1;

    static {
        utilisateurs.add(new Utilisateur("client@lbni.ma", "1234", CLIENT, "Rayane E.", "0612345678", "Casablanca"));
        Utilisateur tgcc = entreprise("tgcc@lbni.ma", "TGCC", "0522000001", "Casablanca", "Gros œuvre", "RC 100001", "1991");
        Utilisateur sgtm = entreprise("sgtm@lbni.ma", "SGTM", "0522000002", "Casablanca", "Travaux publics et bâtiment", "RC 100002", "1946");
        Utilisateur abrar = entreprise("abrar@lbni.ma", "Abrar Center", "0537000003", "Rabat", "Rénovation", "RC 100003", "2015");
        Utilisateur jet = entreprise("jet@lbni.ma", "Jet Contractors", "0522000004", "Casablanca", "Contractant général", "RC 100004", "1994");

        ajouterService("Fourniture matériaux gros oeuvre - TGCC", tgcc, "Matériaux", "Premium", "Casablanca",
                "Zone industrielle", 50000, 400000, "Fourniture de matériaux pour gros oeuvre : ciment, fer, brique.", R.drawable.chantier1);
        ajouterService("Peinture et finitions intérieures - TGCC", tgcc, "Peinture", "Standard", "Casablanca",
                "Centre-ville", 20000, 120000, "Peinture et finitions intérieures pour bâtiments.", R.drawable.bloc3);
        ajouterService("Installation électrique chantier - SGTM", sgtm, "Électricité", "Standard", "Casablanca",
                "Ain Sebaa", 15000, 90000, "Installation électrique de chantier et mise aux normes.", R.drawable.chantier2);
        ajouterService("Pose carrelage hall et parties communes - SGTM", sgtm, "Carrelage", "Premium", "Casablanca",
                "Maarif", 30000, 150000, "Pose de carrelage pour halls et parties communes.", R.drawable.chantier5);
        ajouterService("Rénovation peinture appartement - Abrar Center", abrar, "Peinture", "Économique", "Rabat",
                "Agdal", 5000, 25000, "Rénovation de peinture d'appartement.", R.drawable.chantier4);
        ajouterService("Petits travaux plomberie et maintenance - Abrar Center", abrar, "Plomberie", "Économique", "Rabat",
                "Hay Riad", 500, 8000, "Petits travaux de plomberie et maintenance.", R.drawable.chantier3);
        ajouterService("Climatisation bureaux et locaux techniques - Jet Contractors", jet, "Climatisation", "Premium", "Casablanca",
                "Sidi Maarouf", 40000, 250000, "Climatisation de bureaux et de locaux techniques.", R.drawable.bloc1);
        ajouterService("Fourniture et pose matériaux façade - Jet Contractors", jet, "Matériaux", "Standard", "Casablanca",
                "Bouskoura", 30000, 200000, "Fourniture et pose de matériaux de façade.", R.drawable.bloc2);

        // Une conversation d'exemple pour la démonstration
        Conversation c = new Conversation("client@lbni.ma", "Rayane E.", "tgcc@lbni.ma",
                "TGCC", "Fourniture matériaux gros oeuvre - TGCC");
        c.messages.add(new Message("client@lbni.ma", "Bonjour, êtes-vous disponible pour un devis ?"));
        c.messages.add(new Message("tgcc@lbni.ma", "Bonjour, oui, pouvez-vous préciser votre projet ?"));
        conversations.add(c);
    }

    private static Utilisateur entreprise(String email, String nom, String tel, String ville,
                                          String secteur, String rc, String annee) {
        Utilisateur u = new Utilisateur(email, "1234", ENTREPRISE, nom, tel, ville);
        u.secteur = secteur;
        u.rc = rc;
        u.annee = annee;
        utilisateurs.add(u);
        return u;
    }

    private static void ajouterService(String titre, Utilisateur e, String categorie, String qualite,
                                       String ville, String adresse, int pmin, int pmax,
                                       String description, int image) {
        services.add(new Service(prochainId++, titre, e.nom, e.email, categorie, qualite, ville,
                adresse, pmin, pmax, description, e.telephone, e.email, image));
    }

    public static int nouvelId() {
        return prochainId++;
    }

    public static Utilisateur trouverUtilisateur(String email, String motDePasse) {
        for (Utilisateur u : utilisateurs) {
            if (u.email.equalsIgnoreCase(email) && u.motDePasse.equals(motDePasse)) {
                return u;
            }
        }
        return null;
    }

    public static boolean emailExiste(String email) {
        for (Utilisateur u : utilisateurs) {
            if (u.email.equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    public static Service trouverService(int id) {
        for (Service s : services) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    public static ArrayList<Service> historiqueDe(String email) {
        if (!historiques.containsKey(email)) {
            historiques.put(email, new ArrayList<Service>());
        }
        return historiques.get(email);
    }

    // Ajoute une annonce à l'historique (sans doublon)
    public static void ajouterHistorique(String email, Service s) {
        ArrayList<Service> liste = historiqueDe(email);
        for (Service x : liste) {
            if (x.id == s.id) {
                return;
            }
        }
        liste.add(s);
    }

    // Conversations où l'utilisateur est impliqué
    public static ArrayList<Conversation> conversationsDe(Utilisateur u) {
        ArrayList<Conversation> res = new ArrayList<>();
        for (Conversation c : conversations) {
            if (c.emailClient.equals(u.email) || c.emailEntreprise.equals(u.email)) {
                res.add(c);
            }
        }
        return res;
    }

    public static Conversation trouverOuCreerConversation(Utilisateur client, Service s) {
        for (Conversation c : conversations) {
            if (c.emailClient.equals(client.email) && c.emailEntreprise.equals(s.emailEntreprise)
                    && c.titreAnnonce.equals(s.titre)) {
                return c;
            }
        }
        Conversation c = new Conversation(client.email, client.nom, s.emailEntreprise, s.entreprise, s.titre);
        conversations.add(c);
        return c;
    }
}
