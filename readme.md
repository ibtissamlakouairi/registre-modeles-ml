# ML Model Registry — REST API

## Présentation

Ce projet consiste à développer une API REST permettant aux
data scientists de publier, gérer et évaluer des modèles de
Machine Learning.

Il est réalisé dans le cadre du module Développement d’APIs
et SDLC du Master Data et Intelligence Artificielle à l’INPT.

## Informations académiques

- Établissement : INPT
- Formation : Master Data et Intelligence Artificielle
- Module : Développement d’APIs et SDLC
- Encadrant : Prof. Driss Allaki
- Année universitaire : 2026-2027

## Réalisé par

- LAKOUAIRI Ibtissam
- MAROUANI Salma

## Technologies utilisées

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Jakarta Validation
- H2 Database
- Maven
- Postman
- Git

## Fonctionnalités

### Utilisateurs

- Création d'un utilisateur
- Consultation par identifiant
- Liste paginée et triée
- Modification partielle
- Protection de l'adresse électronique
- Suppression et gestion des relations

### Modèles Machine Learning

- Publication d'un modèle
- Consultation par identifiant
- Liste paginée et triée
- Filtrage par propriétaire
- Filtrage par tag
- Modification partielle
- Protection du propriétaire
- Suppression

### Évaluations

- Création d'une évaluation
- Consultation de la liste des évaluations
- Filtrage par modèle
- Filtrage par auteur
- Validation des métriques
- Suppression

### Tags

- Consultation de la liste des tags

## Architecture

L'application repose sur une architecture en couches.

| Couche | Responsabilité |
|---|---|
| Controller | Gestion des requêtes HTTP |
| Service | Logique métier |
| Repository | Accès aux données |
| Model | Entités JPA |
| DTO | Transfert et validation des données |
| Exception | Gestion centralisée des erreurs |

## Prérequis

- JDK 21
- Git
- Postman
- IntelliJ IDEA (optionnel)

Le projet utilise Maven Wrapper et une base de données
H2 embarquée en mode fichier.

Aucune installation externe de MySQL n'est nécessaire.

## Installation

Cloner le dépôt puis ouvrir le dossier contenant pom.xml.

### Compilation sous Windows

```powershell
.\mvnw.cmd clean compile
```

### Exécution sous Windows

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8089"
```

### Exécution sous Linux ou macOS

```bash
chmod +x mvnw
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8089
```

## URL de base

```text
http://localhost:8089
```

## Base de données

L'application utilise H2 en mode persistant.

```properties
spring.datasource.url=jdbc:h2:file:./data/registre_ml
```

Les données sont conservées localement après le redémarrage
de l'application.

## Endpoints REST

### Utilisateurs

| Méthode | Endpoint | Description |
|---|---|---|
| GET | /users | Liste des utilisateurs |
| GET | /users/{id} | Consultation d'un utilisateur |
| POST | /users | Création |
| PATCH | /users/{id} | Modification partielle |
| DELETE | /users/{id} | Suppression |

### Modèles

| Méthode | Endpoint | Description |
|---|---|---|
| GET | /models | Liste des modèles |
| GET | /models/{id} | Consultation d'un modèle |
| GET | /models/user/{id} | Modèles par utilisateur |
| GET | /models/tag/{tag} | Modèles par tag |
| POST | /models | Création |
| PATCH | /models/{id} | Modification |
| DELETE | /models/{id} | Suppression |

### Évaluations

| Méthode | Endpoint | Description |
|---|---|---|
| GET | /evaluations | Liste des évaluations |
| GET | /evaluations/model/{id} | Par modèle |
| GET | /evaluations/user/{id} | Par auteur |
| POST | /evaluations | Création |
| DELETE | /evaluations/{id} | Suppression |

### Tags

| Méthode | Endpoint | Description |
|---|---|---|
| GET | /tags | Liste des tags |

## Pagination

Exemples de requêtes :

```http
GET /users?page=1&limit=10
GET /models?page=1&limit=10
GET /evaluations?page=1&limit=10
```

## Gestion des erreurs

| Code HTTP | Erreur |
|---|---|
| 400 | PARAMS_NOT_VALID |
| 400 | BODY_NOT_VALID |
| 404 | RESOURCE_NOT_FOUND |
| 404 | PATH_NOT_FOUND |
| 500 | SERVER_ERROR |

## Tests Postman

La collection contient 32 scénarios de test couvrant
les 18 opérations REST demandées.

### Exécution

1. Démarrer l'application Spring Boot.
2. Ouvrir Postman.
3. Cliquer sur Import.
4. Importer le fichier disponible dans le dossier postman.
5. Vérifier la variable baseUrl.
6. Exécuter les requêtes dans l'ordre de 01 à 32.

Les dernières requêtes suppriment les données de test.

## Documentation

- [Rapport du projet](docs/REST_API_LAKOUAIRI_MAROUANI.pdf)
- [Collection Postman](postman/ML_Registry.postman_collection.json)

## Contexte

Projet académique réalisé en binôme dans le cadre du
Master Data et Intelligence Artificielle.