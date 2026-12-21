# TP d’intégration SonarQube

**Najim Badr Eddine · DevOps EMSI G1**

Ce TP utilise Jenkins pour compiler un projet Maven, lancer l’analyse statique (SAST) dans SonarQube Community Build et attendre l’évaluation du *Quality Gate*, c’est-à-dire des critères de qualité associés au projet. L’analyse lit le code et les classes compilées sans exécuter l’application.

## Démarrage

Prérequis pour le pipeline. Docker avec Compose, Git et une connexion aux dépôts d’images et de dépendances.

```sh
docker compose up -d --build
```

1. Ouvrir [SonarQube](http://localhost:9000), initialiser le compte administrateur et changer son mot de passe. Créer un projet local de clé `sonarqube-pipeline-najim-badr-eddine`, puis générer un jeton d’analyse pour ce projet sous **My Account → Security**.
2. Ouvrir [Jenkins](http://localhost:8080). Lire le code de déverrouillage avec `docker compose exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword` et terminer l’assistant. Les extensions nécessaires sont déjà incluses dans l’image Jenkins.
3. Dans **Manage Jenkins → Credentials → (global)**, ajouter une entrée **Secret text**. Définir l’identifiant `sonarqube-token` et coller le jeton SonarQube dans le champ **Secret**.
4. Créer un job **Pipeline**. Sous **Definition**, choisir **Pipeline script from SCM**, puis **Git**. Renseigner l’URL du dépôt GitHub et sa branche par défaut. Pour un dépôt privé, choisir aussi un identifiant Git autorisé à lire le dépôt. Garder `Jenkinsfile` comme chemin du script.
5. Cliquer sur **Build Now** et ouvrir **Console Output**. Après le premier lancement, Jenkins vérifie les changements Git environ toutes les cinq minutes. Dans SonarQube, ouvrir le projet et consulter le **Quality Gate**, les **Issues** et les **Security Hotspots**.

Le conteneur Jenkins appelle SonarQube via `http://sonarqube:9000` sur le réseau Compose. La configuration de démonstration utilise la base embarquée de SonarQube et lie les ports publiés à l’interface locale.

## Compilation seule

Avec Maven et un JDK 17 ou plus récent, à la racine du dépôt.

```sh
mvn -B -ntp clean verify
```

## Exécution du pipeline

Exécution Jenkins **nº 1**, le 21 décembre 2026, sur le commit `3c676b5`. Maven a compilé le projet et produit le JAR. SonarQube a validé le Quality Gate. Le build s’est terminé avec le statut `SUCCESS`.

### Étapes Jenkins

![Jenkins — étapes du build nº 1](captures/jenkins-pipeline.png)

### Journal de l’analyse

![Jenkins — résultat du Quality Gate et statut final](captures/jenkins-console.png)

### Résultats SonarQube

![SonarQube — tableau de bord du projet](captures/sonarqube-resultats.png)

[Lire le rapport](RAPPORT.md)
