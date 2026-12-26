// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity Room : table "message" (un message d'une conversation)
@Entity(tableName = "message")
public class Message {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @ColumnInfo(name = "conversation_id")
    public long conversationId;
    @ColumnInfo(name = "email_auteur")
    public String emailAuteur;
    public String texte;

    public Message(long conversationId, String emailAuteur, String texte) {
        this.conversationId = conversationId;
        this.emailAuteur = emailAuteur;
        this.texte = texte;
    }
}
