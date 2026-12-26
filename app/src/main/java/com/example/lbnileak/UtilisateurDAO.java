// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Rayane
package com.example.lbnileak;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

// DAO Room : accès à la table "utilisateur"
@Dao
public interface UtilisateurDAO {

    @Insert
    long ajouterUtilisateur(Utilisateur u);

    // Retourne l'utilisateur si l'email et le mot de passe sont corrects, sinon null
    @Query("SELECT * FROM utilisateur WHERE LOWER(email) = LOWER(:email) AND mot_de_passe = :motDePasse")
    Utilisateur connecter(String email, String motDePasse);

    @Query("SELECT COUNT(*) FROM utilisateur WHERE LOWER(email) = LOWER(:email)")
    int compterEmail(String email);

    @Query("SELECT COUNT(*) FROM utilisateur")
    int compterUtilisateurs();
}
