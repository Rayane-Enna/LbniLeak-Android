// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity Room : table "conversation" (échange entre un client et une entreprise sur une annonce)
@Entity(tableName = "conversation")
public class Conversation {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @ColumnInfo(name = "email_client")
    public String emailClient;
    @ColumnInfo(name = "nom_client")
    public String nomClient;
    @ColumnInfo(name = "email_entreprise")
    public String emailEntreprise;
    @ColumnInfo(name = "nom_entreprise")
    public String nomEntreprise;
    @ColumnInfo(name = "titre_annonce")
    public String titreAnnonce;

    public Conversation(String emailClient, String nomClient, String emailEntreprise,
                        String nomEntreprise, String titreAnnonce) {
        this.emailClient = emailClient;
        this.nomClient = nomClient;
        this.emailEntreprise = emailEntreprise;
        this.nomEntreprise = nomEntreprise;
        this.titreAnnonce = titreAnnonce;
    }
}
