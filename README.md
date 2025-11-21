# MVC Spring: Application de Gestion des Absences (École Maternelle)

**Technologie :** Spring Boot, Spring Data JPA, Thymeleaf, MySQL

---

## Table des matières
1. [Description du Projet](#1-description-du-projet)
2. [Architecture Technique](#2-architecture-technique)
3. [Structure du Projet](#3-structure-du-projet)
4. [Configuration](#4-configuration)
5. [Fonctionnalités Implémentées](#5-fonctionnalités-implémentées)
6. [Interface Utilisateur (Frontend)](#6-interface-utilisateur-frontend)
7. [Captures d'écran](#7-captures-décran)
8. [Comment Lancer l'Application](#8-comment-lancer-lapplication)

---

## 1. Description du Projet

Ce projet consiste en la mise en place d'une application web basée sur l'architecture **MVC (Modèle-Vue-Contrôleur)** avec le framework **Spring Boot**.
L'objectif principal est de gérer les étudiants d'une école maternelle ainsi que leurs absences. L'application respecte une architecture en couches stricte (Layered Architecture).

## 2. Architecture Technique

L'application est divisée en 4 couches distinctes pour assurer une séparation des responsabilités :

1.  **Couche Web (Controller) :** Gère les requêtes HTTP et communique avec la couche Service. Elle retourne les vues Thymeleaf.
2.  **Couche Service (Business Logic) :** Contient la logique métier. Elle fait le lien entre le Contrôleur et le Repository.
3.  **Couche Repository (DAO) :** Gère la persistance des données via Spring Data JPA.
4.  **Couche Modèle (Domain) :** Représente les entités de la base de données (`Etudiant`, `Absence`).

---

## 3. Structure du Projet

Le projet respecte la structure de package suivante : `com.fstt.spring.atelier6`

```text
src/main/java/com/fstt/spring/atelier6
│
├── Atelier6Application.java       // Classe principale (Main)
│
├── controller
│   ├── EtudiantController.java    // Gestion des étudiants
│   ├── AbsenceController.java     // Gestion des absences
│   └── HomeController.java        // Redirection racine "/"
│
├── model
│   ├── Etudiant.java              // Entité Étudiant (OneToMany vers Absence)
│   └── Absence.java               // Entité Absence (ManyToOne vers Etudiant)
│
├── repository
│   ├── EtudiantRepository.java    // Interface JPA pour Étudiant
│   └── AbsenceRepository.java     // Interface JPA pour Absence
│
└── service
    ├── IEtudiantService.java      // Interface Service Étudiant
    ├── EtudiantServiceImpl.java   // Implémentation Service Étudiant
    ├── IAbsenceService.java       // Interface Service Absence
    └── AbsenceServiceImpl.java    // Implémentation Service Absence
```

---

## 4. Configuration

#### Pré-requis Base de Données (MySQL)

Avant de lancer l'application, un utilisateur spécifique a été configuré pour la sécurité.

```sql
-- Création de la base et de l'utilisateur
CREATE DATABASE IF NOT EXISTS ecole_maternelle_db;
CREATE USER IF NOT EXISTS 'atelier6_user'@'localhost' IDENTIFIED BY 'Atelier6_Pass2024!';
GRANT ALL PRIVILEGES ON ecole_maternelle_db.* TO 'atelier6_user'@'localhost';
FLUSH PRIVILEGES;
```

#### Fichier `application.properties`
Configuration utilisée pour connecter Spring Boot à MySQL :

```Properties
# Configuration de la source de données
spring.datasource.url=jdbc:mysql://localhost:3306/ecole_maternelle_db?createDatabaseIfNotExist=true
spring.datasource.username=atelier6_user
spring.datasource.password=Atelier6_Pass2024!

# Configuration JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Port du serveur (Optionnel si 8080 est occupé)
# server.port=9090
```

## 5. Fonctionnalités Implémentées

#### A. Gestion des Étudiants

- `Visualisation` : Tableau listant tous les étudiants avec leurs groupes.

- `Ajout` : Formulaire pour inscrire un nouvel étudiant (Nom, Prénom, Groupe).

- `Suppression` : Possibilité de supprimer un étudiant de la base de données.

#### B. Gestion des Absences
- `Signalement` : Formulaire permettant d'ajouter une absence pour un étudiant spécifique.

- `Historique` : Les absences s'affichent sous forme de badges (avec date et motif) directement dans la liste des étudiants.
--- 

## 6. Interface Utilisateur (Frontend)

L'interface a été réalisée avec **Thymeleaf** couplé à **Bootstrap 5** pour le design responsive et **FontAwesome** pour les icônes.

- `etudiants.html` : Page principale (Liste).

- `form_etudiant.html` : Création d'étudiant.

- `form_absence.html` : Ajout d'absence.
--- 

## 7. Captures d'écran
Voici un aperçu de la page principale de l'application (/etudiants), affichant la liste des élèves et leurs absences :

![Capture d'écran de l'application](docs/page_home.png)
--- 

## 8. Comment Lancer l'Application
1. Cloner le projet ou extraire l'archive.

2. S'assurer que le service MySQL est démarré.

3. Exécuter la commande Maven :
    ```bash
    mvn spring-boot:run
    ```
   
4. Accéder à l'application via le navigateur : `http://localhost:8080` (Redirection automatique vers  `/etudiants`).

**Réalisé par** Yassine Kamouss.