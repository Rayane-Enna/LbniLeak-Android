# LbniLeak – Application Android

Projet de Développement Mobile (EMSI, 3IIR – G6, groupe 1) — ENNACHACHIBI Rayane, MOUSSAOUI Soufiane — Enseignante : OUSSAHI Salma

Application Android (Java / XML) de mise en relation entre clients et entreprises du BTP, adaptée de notre site web LbniLeak
(React / FastAPI). Elle reprend les fonctionnalités du site (accueil public, recherche, galerie, assistant, connexion / inscription,
profil) et ajoute une messagerie directe client ↔ entreprise ainsi que l'historique des annonces consultées.

Le détail du projet (architecture, notions du cours, choix techniques, répartition, limites) est dans `docs/Rapport_LbniLeak_Android_Grp1.pdf`.
La fiche de conception de la partie 1 est dans `docs/`.

## Lancer l'application
1. Android Studio > **Open** > dossier du projet (celui qui contient `settings.gradle.kts`).
2. Attendre la synchronisation Gradle, puis lancer sur un émulateur ou un téléphone.
3. L'application s'ouvre sur la page d'accueil publique ; la connexion se fait via le menu ⋮ > Connexion.

Comptes de démonstration (mot de passe `1234`) : `client@lbni.ma`, `tgcc@lbni.ma`, `sgtm@lbni.ma`, `abrar@lbni.ma`, `jet@lbni.ma`.

Test de la messagerie : en client, ouvrir une annonce > « Contacter l'entreprise » > écrire un message ; se connecter ensuite avec
`tgcc@lbni.ma` > menu Messages > répondre.

## Structure
- `app/src/main/java/com/example/lbnileak/` : 12 activités + modèles (`Utilisateur`, `Service`, `Message`, `Conversation`), `DonneesFictives`, adaptateurs.
- `app/src/main/res/` : layouts, menus, drawables (images du site), valeurs (couleurs, thème, chaînes).

## Répartition
- Rayane : Login, Inscription, Accueil, DetailService, Galerie, Chatbot, thème, modèles de données, adaptateurs.
- Soufiane : Messages, Discussion, Profil, Historique, MesServices, FormulaireService.

## Génération de l'APK
Build > Generate Bundle(s) / APK(s) > Generate APK(s) → `app/build/outputs/apk/debug/app-debug.apk`.

## Suite prévue
Persistance (SQLite / Room ou API REST vers le back-end du site), thread secondaire avec ProgressBar, API native, Intent implicite et BroadcastReceiver.
