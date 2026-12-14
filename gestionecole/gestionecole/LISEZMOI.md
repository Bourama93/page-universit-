# ScolaPro - Gestion d'ecole (Spring Boot)

## Lancer le projet

1. Creer la base PostgreSQL (pgAdmin ou psql, connecte en `postgres`) :

       CREATE USER ecole_user WITH PASSWORD 'ecole123';
       CREATE DATABASE ecole_db OWNER ecole_user;

2. IntelliJ : File > Open > choisir ce dossier (celui qui contient `pom.xml`).
   Attendre la fin du chargement Maven (barre de progression en bas a droite).
3. Ouvrir `GestionecoleApplication.java` et cliquer sur le triangle vert.
4. Ouvrir http://localhost:8080

## Comptes de test

- Admin : admin@ecole.ml / admin123
- Enseignant : prof@ecole.ml / prof123

## Notes

- Package : `com.example.gestionecole` (adapte a votre projet).
- Bootstrap 5.3.3 et Bootstrap Icons 1.11.3 sont fournis par Maven (WebJars) :
  aucun fichier a telecharger, aucun CDN.
- Les mots de passe de `application.properties` sont ceux du TP.
