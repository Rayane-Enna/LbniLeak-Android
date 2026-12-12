// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

// Base SQLite de l'application (approche directe du cours : SQLiteOpenHelper, ContentValues, Cursor).
// Tables : utilisateur, service, historique, conversation, message.
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "lbnileak.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Appelée une seule fois, à la première ouverture de la base
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE utilisateur (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email TEXT NOT NULL UNIQUE, " +
                "mot_de_passe TEXT NOT NULL, " +
                "type TEXT NOT NULL, " +
                "nom TEXT NOT NULL, " +
                "telephone TEXT, ville TEXT, secteur TEXT, rc TEXT, annee TEXT)");

        db.execSQL("CREATE TABLE service (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titre TEXT NOT NULL, " +
                "entreprise TEXT NOT NULL, " +
                "email_entreprise TEXT NOT NULL, " +
                "categorie TEXT, qualite TEXT, ville TEXT, adresse TEXT, " +
                "prix_min INTEGER, prix_max INTEGER, " +
                "description TEXT, telephone TEXT, image TEXT)");

        db.execSQL("CREATE TABLE historique (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email_client TEXT NOT NULL, " +
                "service_id INTEGER NOT NULL, " +
                "FOREIGN KEY (service_id) REFERENCES service(id))");

        db.execSQL("CREATE TABLE conversation (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email_client TEXT NOT NULL, nom_client TEXT NOT NULL, " +
                "email_entreprise TEXT NOT NULL, nom_entreprise TEXT NOT NULL, " +
                "titre_annonce TEXT NOT NULL)");

        db.execSQL("CREATE TABLE message (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "conversation_id INTEGER NOT NULL, " +
                "email_auteur TEXT NOT NULL, " +
                "texte TEXT NOT NULL, " +
                "FOREIGN KEY (conversation_id) REFERENCES conversation(id))");

        insererDonneesInitiales(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 : aucune migration nécessaire.
    }

    // ---------------------------------------------------------------- Données initiales
    // Dans onCreate on utilise le paramètre db (et non getWritableDatabase()).
    private void insererDonneesInitiales(SQLiteDatabase db) {
        insererUtilisateur(db, "client@lbni.ma", Session.CLIENT, "Rayane E.", "0612345678", "Casablanca", "", "", "");
        insererUtilisateur(db, "tgcc@lbni.ma", Session.ENTREPRISE, "TGCC", "0522000001", "Casablanca", "Gros œuvre", "RC 100001", "1991");
        insererUtilisateur(db, "sgtm@lbni.ma", Session.ENTREPRISE, "SGTM", "0522000002", "Casablanca", "Travaux publics et bâtiment", "RC 100002", "1946");
        insererUtilisateur(db, "abrar@lbni.ma", Session.ENTREPRISE, "Abrar Center", "0537000003", "Rabat", "Rénovation", "RC 100003", "2015");
        insererUtilisateur(db, "jet@lbni.ma", Session.ENTREPRISE, "Jet Contractors", "0522000004", "Casablanca", "Contractant général", "RC 100004", "1994");

        insererService(db, new Service(0, "Fourniture matériaux gros oeuvre - TGCC", "TGCC", "tgcc@lbni.ma", "Matériaux", "Premium",
                "Casablanca", "Zone industrielle", 50000, 400000, "Fourniture de matériaux pour gros oeuvre : ciment, fer, brique.", "0522000001", "chantier1"));
        insererService(db, new Service(0, "Peinture et finitions intérieures - TGCC", "TGCC", "tgcc@lbni.ma", "Peinture", "Standard",
                "Casablanca", "Centre-ville", 20000, 120000, "Peinture et finitions intérieures pour bâtiments.", "0522000001", "bloc3"));
        insererService(db, new Service(0, "Installation électrique chantier - SGTM", "SGTM", "sgtm@lbni.ma", "Électricité", "Standard",
                "Casablanca", "Ain Sebaa", 15000, 90000, "Installation électrique de chantier et mise aux normes.", "0522000002", "chantier2"));
        insererService(db, new Service(0, "Pose carrelage hall et parties communes - SGTM", "SGTM", "sgtm@lbni.ma", "Carrelage", "Premium",
                "Casablanca", "Maarif", 30000, 150000, "Pose de carrelage pour halls et parties communes.", "0522000002", "chantier5"));
        insererService(db, new Service(0, "Rénovation peinture appartement - Abrar Center", "Abrar Center", "abrar@lbni.ma", "Peinture", "Économique",
                "Rabat", "Agdal", 5000, 25000, "Rénovation de peinture d'appartement.", "0537000003", "chantier4"));
        insererService(db, new Service(0, "Petits travaux plomberie et maintenance - Abrar Center", "Abrar Center", "abrar@lbni.ma", "Plomberie", "Économique",
                "Rabat", "Hay Riad", 500, 8000, "Petits travaux de plomberie et maintenance.", "0537000003", "chantier3"));
        insererService(db, new Service(0, "Climatisation bureaux et locaux techniques - Jet Contractors", "Jet Contractors", "jet@lbni.ma", "Climatisation", "Premium",
                "Casablanca", "Sidi Maarouf", 40000, 250000, "Climatisation de bureaux et de locaux techniques.", "0522000004", "bloc1"));
        insererService(db, new Service(0, "Fourniture et pose matériaux façade - Jet Contractors", "Jet Contractors", "jet@lbni.ma", "Matériaux", "Standard",
                "Casablanca", "Bouskoura", 30000, 200000, "Fourniture et pose de matériaux de façade.", "0522000004", "bloc2"));

        // Conversation de démonstration
        ContentValues c = new ContentValues();
        c.put("email_client", "client@lbni.ma");
        c.put("nom_client", "Rayane E.");
        c.put("email_entreprise", "tgcc@lbni.ma");
        c.put("nom_entreprise", "TGCC");
        c.put("titre_annonce", "Fourniture matériaux gros oeuvre - TGCC");
        long idConv = db.insert("conversation", null, c);
        insererMessage(db, idConv, "client@lbni.ma", "Bonjour, êtes-vous disponible pour un devis ?");
        insererMessage(db, idConv, "tgcc@lbni.ma", "Bonjour, oui, pouvez-vous préciser votre projet ?");
    }

    private void insererUtilisateur(SQLiteDatabase db, String email, String type, String nom, String tel,
                                    String ville, String secteur, String rc, String annee) {
        ContentValues v = new ContentValues();
        v.put("email", email);
        v.put("mot_de_passe", "1234");
        v.put("type", type);
        v.put("nom", nom);
        v.put("telephone", tel);
        v.put("ville", ville);
        v.put("secteur", secteur);
        v.put("rc", rc);
        v.put("annee", annee);
        db.insert("utilisateur", null, v);
    }

    private long insererService(SQLiteDatabase db, Service s) {
        return db.insert("service", null, valeursService(s));
    }

    private long insererMessage(SQLiteDatabase db, long conversationId, String emailAuteur, String texte) {
        ContentValues v = new ContentValues();
        v.put("conversation_id", conversationId);
        v.put("email_auteur", emailAuteur);
        v.put("texte", texte);
        return db.insert("message", null, v);
    }

    // ---------------------------------------------------------------- Utilisateurs
    public long ajouterUtilisateur(Utilisateur u) {
        ContentValues v = new ContentValues();
        v.put("email", u.email);
        v.put("mot_de_passe", u.motDePasse);
        v.put("type", u.type);
        v.put("nom", u.nom);
        v.put("telephone", u.telephone);
        v.put("ville", u.ville);
        v.put("secteur", u.secteur);
        v.put("rc", u.rc);
        v.put("annee", u.annee);
        return getWritableDatabase().insert("utilisateur", null, v);
    }

    public boolean emailExiste(String email) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT id FROM utilisateur WHERE LOWER(email) = LOWER(?)", new String[]{email});
        boolean existe = c.getCount() > 0;
        c.close();
        return existe;
    }

    // Retourne l'utilisateur si l'email et le mot de passe sont corrects, sinon null
    public Utilisateur connecter(String email, String motDePasse) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT * FROM utilisateur WHERE LOWER(email) = LOWER(?) AND mot_de_passe = ?",
                new String[]{email, motDePasse});
        Utilisateur u = null;
        if (c.moveToFirst()) {
            u = new Utilisateur(
                    c.getString(c.getColumnIndexOrThrow("email")),
                    c.getString(c.getColumnIndexOrThrow("mot_de_passe")),
                    c.getString(c.getColumnIndexOrThrow("type")),
                    c.getString(c.getColumnIndexOrThrow("nom")),
                    c.getString(c.getColumnIndexOrThrow("telephone")),
                    c.getString(c.getColumnIndexOrThrow("ville")));
            u.secteur = c.getString(c.getColumnIndexOrThrow("secteur"));
            u.rc = c.getString(c.getColumnIndexOrThrow("rc"));
            u.annee = c.getString(c.getColumnIndexOrThrow("annee"));
        }
        c.close();
        return u;
    }

    // ---------------------------------------------------------------- Services (CRUD)
    private ContentValues valeursService(Service s) {
        ContentValues v = new ContentValues();
        v.put("titre", s.titre);
        v.put("entreprise", s.entreprise);
        v.put("email_entreprise", s.emailEntreprise);
        v.put("categorie", s.categorie);
        v.put("qualite", s.qualite);
        v.put("ville", s.ville);
        v.put("adresse", s.adresse);
        v.put("prix_min", s.prixMin);
        v.put("prix_max", s.prixMax);
        v.put("description", s.description);
        v.put("telephone", s.telephone);
        v.put("image", s.image);
        return v;
    }

    private Service lireService(Cursor c) {
        return new Service(
                c.getLong(c.getColumnIndexOrThrow("id")),
                c.getString(c.getColumnIndexOrThrow("titre")),
                c.getString(c.getColumnIndexOrThrow("entreprise")),
                c.getString(c.getColumnIndexOrThrow("email_entreprise")),
                c.getString(c.getColumnIndexOrThrow("categorie")),
                c.getString(c.getColumnIndexOrThrow("qualite")),
                c.getString(c.getColumnIndexOrThrow("ville")),
                c.getString(c.getColumnIndexOrThrow("adresse")),
                c.getInt(c.getColumnIndexOrThrow("prix_min")),
                c.getInt(c.getColumnIndexOrThrow("prix_max")),
                c.getString(c.getColumnIndexOrThrow("description")),
                c.getString(c.getColumnIndexOrThrow("telephone")),
                c.getString(c.getColumnIndexOrThrow("image")));
    }

    public long ajouterService(Service s) {
        return getWritableDatabase().insert("service", null, valeursService(s));
    }

    public int modifierService(Service s) {
        return getWritableDatabase().update("service", valeursService(s), "id = ?",
                new String[]{String.valueOf(s.id)});
    }

    public int supprimerService(long id) {
        SQLiteDatabase db = getWritableDatabase();
        // On retire d'abord le service des historiques qui le contiennent
        db.delete("historique", "service_id = ?", new String[]{String.valueOf(id)});
        return db.delete("service", "id = ?", new String[]{String.valueOf(id)});
    }

    public Service trouverService(long id) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT * FROM service WHERE id = ?", new String[]{String.valueOf(id)});
        Service s = null;
        if (c.moveToFirst()) {
            s = lireService(c);
        }
        c.close();
        return s;
    }

    // Tous les services (ou ceux qui contiennent le texte recherché), parcourus avec le Cursor
    public ArrayList<Service> listerServices(String recherche) {
        Cursor c;
        if (recherche == null || recherche.isEmpty()) {
            c = getReadableDatabase().rawQuery("SELECT * FROM service ORDER BY id", null);
        } else {
            String motif = "%" + recherche + "%";
            c = getReadableDatabase().rawQuery(
                    "SELECT * FROM service WHERE titre LIKE ? OR ville LIKE ? " +
                            "OR categorie LIKE ? OR entreprise LIKE ? ORDER BY id",
                    new String[]{motif, motif, motif, motif});
        }
        ArrayList<Service> liste = new ArrayList<>();
        while (c.moveToNext()) {
            liste.add(lireService(c));
        }
        c.close();
        return liste;
    }

    // Cursor pour le SimpleCursorAdapter de MesServicesActivity (colonnes _id, titre, details)
    public Cursor servicesEntreprise(String emailEntreprise) {
        return getReadableDatabase().rawQuery(
                "SELECT id AS _id, titre, " +
                        "categorie || ' • ' || qualite || ' • ' || ville || ' • ' || " +
                        "prix_min || ' — ' || prix_max || ' MAD' AS details " +
                        "FROM service WHERE email_entreprise = ? ORDER BY titre",
                new String[]{emailEntreprise});
    }

    // ---------------------------------------------------------------- Historique
    public void ajouterHistorique(String emailClient, long serviceId) {
        SQLiteDatabase db = getWritableDatabase();
        Cursor c = db.rawQuery("SELECT id FROM historique WHERE email_client = ? AND service_id = ?",
                new String[]{emailClient, String.valueOf(serviceId)});
        boolean dejaPresent = c.getCount() > 0;
        c.close();
        if (!dejaPresent) {
            ContentValues v = new ContentValues();
            v.put("email_client", emailClient);
            v.put("service_id", serviceId);
            db.insert("historique", null, v);
        }
    }

    // Cursor pour le SimpleCursorAdapter de HistoriqueActivity (colonnes _id, libelle)
    public Cursor historiqueClient(String emailClient) {
        return getReadableDatabase().rawQuery(
                "SELECT h.id AS _id, s.titre || ' — ' || s.entreprise AS libelle " +
                        "FROM historique h JOIN service s ON h.service_id = s.id " +
                        "WHERE h.email_client = ? ORDER BY h.id DESC",
                new String[]{emailClient});
    }

    public int supprimerHistorique(long id) {
        return getWritableDatabase().delete("historique", "id = ?", new String[]{String.valueOf(id)});
    }

    public int viderHistorique(String emailClient) {
        return getWritableDatabase().delete("historique", "email_client = ?", new String[]{emailClient});
    }

    // ---------------------------------------------------------------- Messagerie
    // Retourne l'id de la conversation entre ce client et l'entreprise de l'annonce (créée si besoin)
    public long trouverOuCreerConversation(Utilisateur client, Service s) {
        SQLiteDatabase db = getWritableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id FROM conversation WHERE email_client = ? AND email_entreprise = ? AND titre_annonce = ?",
                new String[]{client.email, s.emailEntreprise, s.titre});
        long id = -1;
        if (c.moveToFirst()) {
            id = c.getLong(c.getColumnIndexOrThrow("id"));
        }
        c.close();
        if (id == -1) {
            ContentValues v = new ContentValues();
            v.put("email_client", client.email);
            v.put("nom_client", client.nom);
            v.put("email_entreprise", s.emailEntreprise);
            v.put("nom_entreprise", s.entreprise);
            v.put("titre_annonce", s.titre);
            id = db.insert("conversation", null, v);
        }
        return id;
    }

    // Cursor pour MessagesActivity (colonnes _id, interlocuteur, titre_annonce)
    public Cursor conversationsDe(Utilisateur u) {
        if (u.type.equals(Session.CLIENT)) {
            return getReadableDatabase().rawQuery(
                    "SELECT id AS _id, nom_entreprise AS interlocuteur, titre_annonce " +
                            "FROM conversation WHERE email_client = ? ORDER BY id DESC",
                    new String[]{u.email});
        } else {
            return getReadableDatabase().rawQuery(
                    "SELECT id AS _id, nom_client AS interlocuteur, titre_annonce " +
                            "FROM conversation WHERE email_entreprise = ? ORDER BY id DESC",
                    new String[]{u.email});
        }
    }

    // Cursor pour DiscussionActivity (colonnes _id, auteur, texte) : "Moi" ou le nom de l'interlocuteur
    public Cursor messagesDe(long conversationId, String monEmail, String interlocuteur) {
        return getReadableDatabase().rawQuery(
                "SELECT id AS _id, CASE WHEN email_auteur = ? THEN 'Moi' ELSE ? END AS auteur, texte " +
                        "FROM message WHERE conversation_id = ? ORDER BY id",
                new String[]{monEmail, interlocuteur, String.valueOf(conversationId)});
    }

    public long ajouterMessage(long conversationId, String emailAuteur, String texte) {
        return insererMessage(getWritableDatabase(), conversationId, emailAuteur, texte);
    }
}
