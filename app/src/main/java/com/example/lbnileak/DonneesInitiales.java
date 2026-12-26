// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

// Données de départ insérées avec les DAO Room, une seule fois (quand la base est vide).
public class DonneesInitiales {

    public static void remplir(AppDataBase db) {
        if (db.utilisateurDAO().compterUtilisateurs() > 0) {
            return; // déjà rempli
        }
        UtilisateurDAO utilisateurDAO = db.utilisateurDAO();
        ServiceDAO serviceDAO = db.serviceDAO();

        ajouterUtilisateur(utilisateurDAO, "client@lbni.ma", Session.CLIENT, "Rayane E.", "0612345678", "Casablanca", "", "", "");
        ajouterUtilisateur(utilisateurDAO, "tgcc@lbni.ma", Session.ENTREPRISE, "TGCC", "0522000001", "Casablanca", "Gros œuvre", "RC 100001", "1991");
        ajouterUtilisateur(utilisateurDAO, "sgtm@lbni.ma", Session.ENTREPRISE, "SGTM", "0522000002", "Casablanca", "Travaux publics et bâtiment", "RC 100002", "1946");
        ajouterUtilisateur(utilisateurDAO, "abrar@lbni.ma", Session.ENTREPRISE, "Abrar Center", "0537000003", "Rabat", "Rénovation", "RC 100003", "2015");
        ajouterUtilisateur(utilisateurDAO, "jet@lbni.ma", Session.ENTREPRISE, "Jet Contractors", "0522000004", "Casablanca", "Contractant général", "RC 100004", "1994");

        serviceDAO.ajouterService(new Service(0, "Fourniture matériaux gros oeuvre - TGCC", "TGCC", "tgcc@lbni.ma", "Matériaux", "Premium",
                "Casablanca", "Zone industrielle", 50000, 400000, "Fourniture de matériaux pour gros oeuvre : ciment, fer, brique.", "0522000001", "chantier1"));
        serviceDAO.ajouterService(new Service(0, "Peinture et finitions intérieures - TGCC", "TGCC", "tgcc@lbni.ma", "Peinture", "Standard",
                "Casablanca", "Centre-ville", 20000, 120000, "Peinture et finitions intérieures pour bâtiments.", "0522000001", "bloc3"));
        serviceDAO.ajouterService(new Service(0, "Installation électrique chantier - SGTM", "SGTM", "sgtm@lbni.ma", "Électricité", "Standard",
                "Casablanca", "Ain Sebaa", 15000, 90000, "Installation électrique de chantier et mise aux normes.", "0522000002", "chantier2"));
        serviceDAO.ajouterService(new Service(0, "Pose carrelage hall et parties communes - SGTM", "SGTM", "sgtm@lbni.ma", "Carrelage", "Premium",
                "Casablanca", "Maarif", 30000, 150000, "Pose de carrelage pour halls et parties communes.", "0522000002", "chantier5"));
        serviceDAO.ajouterService(new Service(0, "Rénovation peinture appartement - Abrar Center", "Abrar Center", "abrar@lbni.ma", "Peinture", "Économique",
                "Rabat", "Agdal", 5000, 25000, "Rénovation de peinture d'appartement.", "0537000003", "chantier4"));
        serviceDAO.ajouterService(new Service(0, "Petits travaux plomberie et maintenance - Abrar Center", "Abrar Center", "abrar@lbni.ma", "Plomberie", "Économique",
                "Rabat", "Hay Riad", 500, 8000, "Petits travaux de plomberie et maintenance.", "0537000003", "chantier3"));
        serviceDAO.ajouterService(new Service(0, "Climatisation bureaux et locaux techniques - Jet Contractors", "Jet Contractors", "jet@lbni.ma", "Climatisation", "Premium",
                "Casablanca", "Sidi Maarouf", 40000, 250000, "Climatisation de bureaux et de locaux techniques.", "0522000004", "bloc1"));
        serviceDAO.ajouterService(new Service(0, "Fourniture et pose matériaux façade - Jet Contractors", "Jet Contractors", "jet@lbni.ma", "Matériaux", "Standard",
                "Casablanca", "Bouskoura", 30000, 200000, "Fourniture et pose de matériaux de façade.", "0522000004", "bloc2"));

        // Conversation de démonstration
        long idConv = db.conversationDAO().ajouterConversation(new Conversation("client@lbni.ma", "Rayane E.",
                "tgcc@lbni.ma", "TGCC", "Fourniture matériaux gros oeuvre - TGCC"));
        db.messageDAO().ajouterMessage(new Message(idConv, "client@lbni.ma", "Bonjour, êtes-vous disponible pour un devis ?"));
        db.messageDAO().ajouterMessage(new Message(idConv, "tgcc@lbni.ma", "Bonjour, oui, pouvez-vous préciser votre projet ?"));
    }

    private static void ajouterUtilisateur(UtilisateurDAO dao, String email, String type, String nom, String tel,
                                           String ville, String secteur, String rc, String annee) {
        Utilisateur u = new Utilisateur(email, "1234", type, nom, tel, ville);
        u.secteur = secteur;
        u.rc = rc;
        u.annee = annee;
        dao.ajouterUtilisateur(u);
    }
}
