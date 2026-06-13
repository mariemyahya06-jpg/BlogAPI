# BlogAPI - TP2 Spring Boot

## Description

**BlogAPI** est une application de blog simple developpee avec Spring Boot.
Elle permet de gerer des **articles** et leurs **commentaires** via une API REST,
ainsi qu'une interface web realisee avec Thymeleaf pour visualiser les articles,
consulter les commentaires et interagir avec le backend (lister, afficher, ajouter).

## Technologies utilisees

- **Spring Boot** — framework principal de l'application
- **Spring Web** — creation de l'API REST
- **Spring Data JPA** — accees et persistance des donnees
- **H2 Database** — base de donnees en memoire (profil `dev`)
- **MySQL** — base de donnees de production (profil `prod`)
- **Thymeleaf** — interface web de visualisation
- **Swagger / OpenAPI** — documentation interactive de l'API
- **Spring Security** — protection des endpoints (authentification Basic)
- **Git / GitHub** — gestion de versions
- **Docker** — conteneurisation de l'application
- **Render** — hebergement et deploiement continu

## Liens du projet

- **Depot GitHub :** https://github.com/mariemyahya06-jpg/BlogAPI
- **Application deployee (Render) :** https://blogapi-jekd.onrender.com
- **API REST :** https://blogapi-jekd.onrender.com/api/articles
- **Interface Thymeleaf :** https://blogapi-jekd.onrender.com/articles
- **Documentation Swagger :** https://blogapi-jekd.onrender.com/swagger-ui/index.html

> Remarque : l'offre gratuite de Render met le service en veille apres une periode
> d'inactivite. Le premier appel peut donc prendre 30 a 60 secondes (reveil du service).

## Modele de donnees et relation

L'application repose sur deux entites liees par une relation **One-To-Many / Many-To-One** :

- Un **Article** possede plusieurs **Comment** (`@OneToMany`).
- Un **Comment** appartient a un seul **Article** (`@ManyToOne`).

### Gestion de la recursion infinie (JSON)

Comme la relation est bidirectionnelle (`Article` -> `Comment` -> `Article`), une
serialisation directe des entites provoquerait une **recursion infinie** en JSON.
Pour l'eviter, les controleurs ne renvoient jamais les entites directement : ils
utilisent une couche de **DTOs** (`ArticleDTO`, `CommentDTO`, `ArticleRequest`,
`CommentRequest`). Le `CommentDTO` ne contient pas de reference retour vers l'article,
ce qui rompt le cycle et garantit une reponse JSON propre.

## Endpoints principaux de l'API

| Methode | Endpoint | Description | Acces |
|---|---|---|---|
| GET | `/api/articles` | Liste tous les articles | Public |
| GET | `/api/articles/{id}` | Detail d'un article + ses commentaires | Public |
| POST | `/api/articles` | Cree un article | ROLE_ADMIN |
| GET | `/api/articles/{id}/comments` | Commentaires d'un article | Public |
| POST | `/api/articles/{id}/comments` | Ajoute un commentaire | ROLE_ADMIN |

## Gestion du code avec Git

Le projet utilise deux branches, conformement aux consignes du TP :

- **`dev`** : branche de developpement, ou se font les modifications et les tests.
- **`main`** : branche stable correspondant a la version de production.

Une fois les fonctionnalites validees sur `dev`, elles sont fusionnees (`merge`) vers
`main`. Render est connecte a la branche `main` et **redeploie automatiquement**
l'application a chaque mise a jour de celle-ci.

## Etude comparative des hebergeurs

| Critere | Render | Railway | Vercel | Netlify |
|---|---|---|---|---|
| Facilite d'utilisation | Tres simple (connexion GitHub + Dockerfile) | Simple, oriente developpeurs | Tres simple mais oriente frontend | Tres simple mais oriente frontend |
| Integration avec GitHub | Oui, deploiement automatique | Oui, deploiement automatique | Oui, deploiement automatique | Oui, deploiement automatique |
| Support du backend (Spring Boot) | Oui, via Docker (Java 21) | Oui, supporte Java / Docker | Non adapte (serverless JS, pas de backend persistant) | Non adapte (sites statiques / JAMstack) |
| Support des bases de donnees | PostgreSQL geree (gratuit, limite) ; MySQL via service externe | Bases integrees (MySQL, PostgreSQL) | Aucune base geree | Aucune base geree |
| Limites de la version gratuite | Service mis en veille apres inactivite ; ressources limitees | Credit d'essai limite, plus de reel palier gratuit permanent | Pense pour le frontend ; pas de backend Java persistant | Pense pour le frontend ; pas de backend Java persistant |

### Justification du choix : Render

Nous avons choisi **Render** pour heberger BlogAPI pour plusieurs raisons :

- Il permet le **deploiement directement depuis GitHub**, sans configuration complexe.
- Il prend en charge **Docker**, indispensable pour heberger une application
  **Spring Boot (Java 21)**, contrairement a Vercel et Netlify qui sont concus pour le
  frontend et ne supportent pas un backend Java persistant.
- Il offre un **deploiement automatique** a chaque mise a jour de la branche `main`.
- Son **offre gratuite** est suffisante pour un projet academique et ne necessite pas de
  carte bancaire.
- Sa prise en main est **simple et rapide**, ideale dans un contexte universitaire.

Railway reste une bonne alternative (support natif du backend et bases de donnees
integrees), mais son offre gratuite est devenue plus restreinte. Vercel et Netlify ne
conviennent pas a un backend Spring Boot persistant.

## Execution en local

Pour lancer l'application localement :

```bash
mvnw.cmd spring-boot:run
```

- Le profil actif par defaut est **`dev`** (base de donnees H2 en memoire).
- Interface web : http://localhost:8086/articles
- API REST : http://localhost:8086/api/articles
- Documentation Swagger : http://localhost:8086/swagger-ui/index.html
- Console H2 : http://localhost:8086/h2-console (JDBC URL : `jdbc:h2:mem:blogdb`, utilisateur : `sa`, mot de passe : vide)

### Profils disponibles

| Profil | Base de donnees | Usage |
|---|---|---|
| `dev` | H2 (en memoire) | Developpement local (profil par defaut) |
| `prod` | MySQL | Production / deploiement |

Pour lancer en profil production : `-Dspring.profiles.active=prod`.

## Authentification

Les operations de lecture (GET) sont publiques. Les operations de creation (POST)
necessitent une authentification **Basic Auth** avec le role **ADMIN** :

- Utilisateur : `maryem`
- Mot de passe : `1234`
