# TP5 - Application de Gestion des Contacts

**Auteur :** Khaoula Amellal

---

## Description

Ce projet est une application web Java EE de gestion de contacts, développée dans le cadre d'un travail pratique. Elle permet de gérer une liste de contacts stockés dans une base de données MySQL, en offrant les opérations classiques de consultation, création, modification, suppression et recherche.

---

## Architecture

Le projet suit le patron de conception **MVC (Modèle - Vue - Contrôleur)** :

- **Modèle** (`src/main/java/model/`) :
  - `Contact.java` — classe entité représentant un contact
  - `ContactFacade.java` — couche d'accès aux données (DAO), gère toutes les requêtes SQL via JDBC

- **Vue** (`src/main/webapp/`) :
  - `accueil.jsp` — page principale avec la liste des contacts
  - `addContact.jsp` — formulaire d'ajout d'un contact
  - `removeContact.jsp` — formulaire de suppression d'un contact
  - `updateContact.jsp` — formulaire de modification d'un contact (en deux étapes)
  - `searchContact.jsp` — formulaire et résultats de recherche
  - `test.jsp` — page de test JSTL
  - `testDB.jsp` — page de test de la connexion MySQL

- **Contrôleur** (`src/main/java/controller/`) :
  - `ControllerServlet.java` — servlet unique qui reçoit toutes les requêtes et les redirige vers les bonnes vues/actions

---

## Fonctionnalités

| Action | Description |
|--------|-------------|
| Afficher | Liste tous les contacts stockés en base de données |
| Ajouter | Crée un nouveau contact via un formulaire |
| Modifier | Met à jour les informations d'un contact existant |
| Supprimer | Supprime un contact après confirmation |
| Rechercher | Recherche par prénom, nom ou email (recherche partielle) |

---

## Technologies utilisées

- **Java 17**
- **Jakarta EE 6 / Servlet 6.0**
- **JSTL 3.0** (Jakarta Standard Tag Library)
- **JDBC** avec **MySQL Connector/J 9.1**
- **Apache Tomcat 10.1**
- **HTML / CSS** (styles intégrés dans les JSP)
- **Eclipse IDE** (projet Eclipse Dynamic Web Project)

---

## Configuration de la base de données

Avant de lancer l'application, il faut :

1. Créer une base de données MySQL nommée `tp5_contacts`
2. Créer la table `contact` avec la structure suivante :

```sql
CREATE TABLE contact (
    ID_CONTACT INT AUTO_INCREMENT PRIMARY KEY,
    FIRSTNAME  VARCHAR(100),
    LASTNAME   VARCHAR(100),
    EMAIL      VARCHAR(150),
    PHONE      VARCHAR(20),
    ADDRESS    VARCHAR(255)
);
```

3. Mettre à jour les paramètres de connexion dans `ContactFacade.java` si nécessaire :
   - `USERNAME` : nom d'utilisateur MySQL (par défaut `root`)
   - `PASSWORD` : mot de passe MySQL (par défaut vide)

---

## Lancement

1. Importer le projet dans Eclipse en tant que **Dynamic Web Project**
2. Configurer un serveur **Apache Tomcat 10.1**
3. Déployer le projet et accéder à l'application via :  
   `http://localhost:8080/TP5_Contacts/ControllerServlet`
