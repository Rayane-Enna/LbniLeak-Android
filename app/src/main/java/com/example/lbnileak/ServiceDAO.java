// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import android.database.Cursor;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

// DAO Room : accès à la table "service" (CRUD complet)
@Dao
public interface ServiceDAO {

    @Insert
    long ajouterService(Service s);

    @Update
    int modifierService(Service s);

    @Delete
    int supprimerService(Service s);

    @Query("SELECT * FROM service WHERE id = :id")
    Service getService(long id);

    @Query("SELECT * FROM service ORDER BY id")
    List<Service> getServices();

    // Recherche : motif = "%texte%"
    @Query("SELECT * FROM service WHERE titre LIKE :motif OR ville LIKE :motif "
            + "OR categorie LIKE :motif OR entreprise LIKE :motif ORDER BY id")
    List<Service> rechercherServices(String motif);

    // Cursor pour le SimpleCursorAdapter de MesServicesActivity (colonne _id obligatoire)
    @Query("SELECT id AS _id, titre, "
            + "categorie || ' • ' || qualite || ' • ' || ville || ' • ' || "
            + "prix_min || ' — ' || prix_max || ' MAD' AS details "
            + "FROM service WHERE email_entreprise = :emailEntreprise ORDER BY titre")
    Cursor afficherServicesEntreprise(String emailEntreprise);
}
