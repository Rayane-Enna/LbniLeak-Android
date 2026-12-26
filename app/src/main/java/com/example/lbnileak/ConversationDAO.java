// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.database.Cursor;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

// DAO Room : accès à la table "conversation"
@Dao
public interface ConversationDAO {

    @Insert
    long ajouterConversation(Conversation c);

    @Query("SELECT * FROM conversation WHERE email_client = :emailClient "
            + "AND email_entreprise = :emailEntreprise AND titre_annonce = :titreAnnonce")
    Conversation trouverConversation(String emailClient, String emailEntreprise, String titreAnnonce);

    // Cursors pour le SimpleCursorAdapter de MessagesActivity (colonnes _id, interlocuteur, titre_annonce)
    @Query("SELECT id AS _id, nom_entreprise AS interlocuteur, titre_annonce "
            + "FROM conversation WHERE email_client = :email ORDER BY id DESC")
    Cursor afficherConversationsClient(String email);

    @Query("SELECT id AS _id, nom_client AS interlocuteur, titre_annonce "
            + "FROM conversation WHERE email_entreprise = :email ORDER BY id DESC")
    Cursor afficherConversationsEntreprise(String email);
}
