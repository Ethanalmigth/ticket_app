#  Ticket App - Application de gestion de tickets
Cette application permet à un utilisateur de créer, consulter, modifier et supprimer des tickets de support.  
Le backend est développé avec spring Boot, le frontend avec Nuxt.js, et la base de données est PostgreSQL.  
L'API est sécurisée avec JWt.

# Instructions d’installation et d’exécution du projet

## Prérequis
- Java 17 ou supérieur
- Node.js 16 ou supérieur
- PostgreSQL

## Créer la base de données
CREATE DATABASE ticketdb;

## Lancer le backend
cd ticket_backend
dans le terminal faire mvn spring-boot:run
serveur démarrera sur http://localhost:8080

## Lancer le frontend
cd ticket_front
dans le terminal faire npm install ensuite
dans le terminal faire npm run dev
le frontend démarrera sur http://localhost:3000

# Choix techniques

## Driver — PostgreSQL JDBC Driver (postgresql)

Permet à Java de communiquer avec PostgreSQL via JDBC
Déclaré dans le pom.xml : org.postgresql:postgresql
Configuré via spring.datasource.url dans application.properties

## ORM — Hibernate / JPA

Évite d'écrire du SQL brut
Mapping automatique entre entités Java et tables PostgreSQL
Utilisation de @Entity, @OneToMany, @ManyToOne pour modéliser les relations


## Sécurité — Spring Security + JWT

Spring Security pour sécuriser les endpoints de l'API
JWT (JSON Web Token) pour une authentification stateless : pas de session côté serveur
Chaque requête contient le token dans le header Authorization: Bearer <token>
Filtre personnalisé JwtAuthFilter pour valider le token à chaque requête
Les mots de passe sont hashés avec BCrypt avant stockage en base


## UI — Bootstrap 5 + Bootstrap Icons

Framework CSS pour un design responsive sans effort
Composants prêts à l'emploi (boutons, tableaux, cartes, formulaires)
Bootstrap Icons pour les icônes (bi-pencil, bi-trash, bi-send...)
Intégré via CDN dans le projet Nuxt

# Point d'amélioration

filtrage des tickets par statut

recherche par titre

pagination de la liste des tickets

Protection des routes coter frontend
