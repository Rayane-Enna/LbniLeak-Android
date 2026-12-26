// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import androidx.room.Database;
import androidx.room.RoomDatabase;

// Base de données Room : déclare les entités et donne accès aux DAO.
// Room génère l'implémentation (AppDataBase_Impl) lors de la compilation.
@Database(
        entities = {Utilisateur.class, Service.class, Historique.class, Conversation.class, Message.class},
        version = 1,
        exportSchema = false)
public abstract class AppDataBase extends RoomDatabase {

    // Nom du fichier SQLite, utilisé par Room.databaseBuilder() dans les activités
    public static final String NOM_FICHIER = "lbnileak_room.db";

    public abstract UtilisateurDAO utilisateurDAO();

    public abstract ServiceDAO serviceDAO();

    public abstract HistoriqueDAO historiqueDAO();

    public abstract ConversationDAO conversationDAO();

    public abstract MessageDAO messageDAO();
}
