

#  Social Network API & DevSecOps Pipeline

    

##  À propos du projet

Bienvenue sur le dépôt de notre projet Social Network API.
Ce projet a été réalisé avec un double objectif :

1.  Backend : Concevoir une API RESTful robuste respectant le niveau 3 du modèle de maturité de Richardson (HATEOAS), permettant de gérer des utilisateurs, des publications et des commentaires.
2.  DevSecOps  : Industrialiser cette application via un pipeline CI/CD complet et sécurisé, intégrant les meilleures pratiques de sécurité (Shift-Left) et d'automatisation.

L'ambition n'était pas seulement de coder, mais de construire une "usine logicielle" capable de livrer du code de qualité de manière continue et sûre.

-----

##  Architecture Technique

### Stack Technologique

  * **Langage :** Java 17
  * **Framework :** Spring Boot 3 (Web, Data JPA, Validation)
  * **Base de données :** H2 (In-Memory pour dev) / PostgreSQL (Prod)
  * **Build Tool :** Maven
  * **Conteneurisation :** Docker (Multi-stage builds)
  * **Orchestration CI/CD :** GitLab CI

### Fonctionnalités de l'API

  * CRUD complet pour Utilisateurs, Posts, Commentaires.
  * **Pagination & Tri** natifs.
  * **Filtrage** avancé (recherche par mots-clés, tags).
  * **HATEOAS :** Navigation via liens hypermédias.
  * **Gestion d'erreurs** centralisée (`@ControllerAdvice`).

-----

##  Stratégie DevSecOps (Le Cœur du Projet)

Nous avons mis en place une approche **"Security by Design"**. La sécurité n'est pas une étape finale, elle est intégrée à chaque commit.

### 1\. Hygiène VCS (Local)

Avant même que le code n'arrive sur GitLab, un **Pre-Commit Hook** local analyse les fichiers pour empêcher l'envoi de secrets (clés API, mots de passe).

  * *Technique :* Script Bash regex.
  * *Résultat :* Blocage immédiat du commit si un pattern sensible est détecté.

### 2\. Pipeline CI/CD Automatisé (`.gitlab-ci.yml`)

Notre pipeline est orchestré en 4 étapes séquentielles :

####  Stage 1 : Test

  * Exécution des tests unitaires et d'intégration avec Maven.
  * Garantie de non-régression fonctionnelle.

####  Stage 2 : Sécurité (SCA & SAST)

C'est notre **"Quality Gate"**. Nous utilisons **Trivy** pour :

  * **SCA (Software Composition Analysis) :** Vérifier les vulnérabilités dans les dépendances (`pom.xml`).
  * **SAST (Static Application Security Testing) :** Scanner le code pour détecter des secrets ou des mauvaises configurations.
  * **Politique :** Le pipeline **s'arrête net (Fail)** si une vulnérabilité `CRITICAL` est trouvée.

####  Stage 3 : Package (Build)

  * Construction d'une image Docker optimisée (taille réduite grâce au multi-stage build).
  * **Container Scanning :** L'image finale est scannée une dernière fois avant d'être poussée sur le registre (Docker Hub) pour s'assurer que l'OS du conteneur (Alpine) est sûr.

####  Stage 4 : Deploy & DAST

  * Déploiement automatique du conteneur sur un environnement de recette.
  * **Smoke Test :** Vérification de la bonne santé de l'API (Curl).
  * **DAST (Dynamic Analysis) :** Lancement d'un audit dynamique avec **OWASP ZAP** contre l'application en cours d'exécution pour détecter des failles web (XSS, Headers manquants, etc.).

-----

##  Installation et Démarrage Local

Pour tester le projet sur votre machine :

### Prérequis

  * Java 17+
  * Maven
  * Docker

### Lancer l'application

```bash
# 1. Cloner le dépôt
git clone <votre-url-gitlab>

# 2. Compiler le projet
mvn clean install

# 3. Lancer via Maven
mvn spring-boot:run
```

L'API sera accessible sur `http://localhost:8080`.
La documentation Swagger est disponible sur : `http://localhost:8080/swagger-ui.html`

### Lancer via Docker

```bash
# Construire l'image
docker build -t social-network-api .

# Lancer le conteneur
docker run -p 8080:8080 social-network-api
```

-----

##  Structure des Rapports de Sécurité

À chaque exécution du pipeline, des artefacts sont générés pour assurer la traçabilité des audits :

  * `sast-report.json` : Rapport détaillé des vulnérabilités statiques (Trivy).
  * `zap-report.html` : Rapport visuel des tests d'intrusion dynamiques (OWASP ZAP).

Ces rapports sont téléchargeables directement depuis l'interface GitLab ("Job Artifacts").

-----

## OUGOUZALE OUSSAMA

Ce projet a été réalisé par :

  * **[Votre Nom]**
  * **[Nom de votre Binôme]**

-----

*Projet Académique - REST APIs & DevOps 2025*