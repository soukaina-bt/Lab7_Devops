# Mon Application Qualité

## Présentation

Ce projet consiste à mettre en place une démarche d'amélioration et de contrôle de la qualité du code source d'une application Java avec **Maven, SonarQube et GitHub Actions**.

L'objectif est d'automatiser la compilation, l'exécution des tests et l'analyse statique du code afin de détecter les problèmes de qualité et de sécurité.

## Technologies utilisées

- **Java** : développement de l'application.
- **Maven** : gestion des dépendances et automatisation du build.
- **JUnit** : exécution des tests unitaires.
- **JaCoCo** : mesure de la couverture des tests.
- **SonarQube** : analyse de la qualité du code.
- **Docker** : déploiement local de SonarQube.
- **GitHub Actions** : automatisation du pipeline CI/CD.

## Architecture du projet

```text
mon-app-qualite/
│
├── .github/
│   └── workflows/
│       └── ci.yml
│
├── src/
│   ├── main/
│   │   └── java/
│   └── test/
│       └── java/
│
├── pom.xml
├── README.md
└── .gitignore
```

## Fonctionnalités

- Compilation automatique du projet avec Maven.
- Exécution des tests unitaires avec JUnit.
- Génération du rapport de couverture avec JaCoCo.
- Analyse statique du code avec SonarQube.
- Automatisation des vérifications avec GitHub Actions.

## Exécution locale

### 1. Prérequis

- JDK 17 ou supérieur.
- Maven.
- Docker Desktop.
- SonarQube exécuté localement.

### 2. Compiler et tester le projet

```bash
mvn clean verify
```

### 3. Lancer l'analyse SonarQube

```bash
mvn clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token=YOUR_TOKEN
```

Remplacer `YOUR_TOKEN` par un token SonarQube personnel.

### 4. Consulter les résultats

Accéder à :

http://localhost:9000

Consulter le tableau de bord du projet pour examiner les indicateurs de qualité du code.

## Intégration continue

Le workflow GitHub Actions, situé dans `.github/workflows/ci.yml`, permet d'automatiser les étapes de compilation et de test lors des événements configurés dans le dépôt.

Le token SonarQube doit être stocké dans les **GitHub Actions Secrets** et non directement dans le code source.

## Objectif final

Mettre en place un processus automatisé permettant de garantir une meilleure qualité du code, de détecter les anomalies rapidement et de faciliter la maintenance de l'application.

---

