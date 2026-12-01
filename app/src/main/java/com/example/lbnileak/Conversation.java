// Projet LbniLeak - Développement Mobile (EMSI) - Responsable : Soufiane
package com.example.lbnileak;

import java.util.ArrayList;

// Discussion directe entre un client et une entreprise
public class Conversation {
    public String emailClient;
    public String nomClient;
    public String emailEntreprise;
    public String nomEntreprise;
    public String titreAnnonce;
    public ArrayList<Message> messages = new ArrayList<>();

    public Conversation(String emailClient, String nomClient, String emailEntreprise,
                        String nomEntreprise, String titreAnnonce) {
        this.emailClient = emailClient;
        this.nomClient = nomClient;
        this.emailEntreprise = emailEntreprise;
        this.nomEntreprise = nomEntreprise;
        this.titreAnnonce = titreAnnonce;
    }
}
