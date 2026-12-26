// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import android.database.Cursor;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

// DAO Room : accès à la table "historique"
@Dao
public interface HistoriqueDAO {

    @Insert
    long ajouterHistorique(Historique h);

    @Delete
    int supprimerHistorique(Historique h);

    @Query("SELECT * FROM historique WHERE id = :id")
    Historique getHistorique(long id);

    @Query("SELECT COUNT(*) FROM historique WHERE email_client = :emailClient AND service_id = :serviceId")
    int compter(String emailClient, long serviceId);

    // Cursor pour le SimpleCursorAdapter de HistoriqueActivity (colonnes _id, libelle)
    @Query("SELECT h.id AS _id, s.titre || ' — ' || s.entreprise AS libelle "
            + "FROM historique h JOIN service s ON h.service_id = s.id "
            + "WHERE h.email_client = :emailClient ORDER BY h.id DESC")
    Cursor afficherHistorique(String emailClient);

    @Query("DELETE FROM historique WHERE email_client = :emailClient")
    int viderHistorique(String emailClient);

    // Utilisée avant la suppression d'un service
    @Query("DELETE FROM historique WHERE service_id = :serviceId")
    int supprimerPourService(long serviceId);
}
