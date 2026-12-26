// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.database.Cursor;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

// DAO Room : accès à la table "message"
@Dao
public interface MessageDAO {

    @Insert
    long ajouterMessage(Message m);

    // Cursor pour DiscussionActivity (colonnes _id, auteur, texte) : "Moi" ou le nom de l'interlocuteur
    @Query("SELECT id AS _id, CASE WHEN email_auteur = :monEmail THEN 'Moi' ELSE :interlocuteur END AS auteur, texte "
            + "FROM message WHERE conversation_id = :conversationId ORDER BY id")
    Cursor afficherMessages(long conversationId, String monEmail, String interlocuteur);
}
