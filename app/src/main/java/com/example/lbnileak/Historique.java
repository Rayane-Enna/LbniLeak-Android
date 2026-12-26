// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity Room : table "historique" (annonce consultée par un client)
@Entity(tableName = "historique")
public class Historique {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @ColumnInfo(name = "email_client")
    public String emailClient;
    @ColumnInfo(name = "service_id")
    public long serviceId;

    public Historique(String emailClient, long serviceId) {
        this.emailClient = emailClient;
        this.serviceId = serviceId;
    }
}
