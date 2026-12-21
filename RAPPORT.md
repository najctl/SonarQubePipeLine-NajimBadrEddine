# Rapport de TP — Intégration SonarQube

**Najim Badr Eddine · DevOps EMSI G1**

## Objectif et méthode

Intégrer un contrôle de sécurité statique à une intégration continue. Jenkins récupère le dépôt, Maven compile le projet, puis SonarScanner dépose le rapport d’analyse auprès de SonarQube. Le scanner attend jusqu’à 300 secondes que SonarQube termine l’évaluation du Quality Gate. Jenkins marque l’étape en échec si le seuil échoue ou si l’attente expire.

## Projet analysé

L’énoncé Classroom ne contient aucun fichier de départ. Le projet Maven d’exemple est un petit catalogue Java, sans serveur Web. `Catalogue.java` contient des exemples de prévention et deux défauts de qualité à examiner en analyse statique.

| Cas | Examen du code |
| --- | --- |
| Injection SQL | `containsTitle` sépare la requête des données avec `PreparedStatement` et `setString`. |
| XSS (exécution de script dans le navigateur) | `renderTitle` encode les caractères spéciaux avant d’insérer le titre dans le texte d’un paragraphe HTML. |
| Condition dupliquée | Dans `category`, la deuxième branche répète le test de la première. Elle ne peut jamais être sélectionnée. |
| Aléa non cryptographique | `decorativeIndex` utilise `Math.random()` pour un index décoratif. Si SonarQube le signale comme point sensible, le contexte d’usage permet de décider de la suite. |

## Résultats

Le 21 décembre 2026, le build Jenkins **nº 1** a récupéré le commit `3c676b5`. La commande `mvn -B -ntp clean verify` a compilé la classe Java et produit `target/sonarqube-pipeline-1.0.0.jar`. Maven a indiqué qu’aucun test automatisé n’était présent.

SonarScanner a transmis le rapport à **SonarQube Community Build 26.12.0.136340**. Le scanner a affiché `QUALITY GATE STATUS: PASSED` et Jenkins a conclu par `Finished: SUCCESS`.

SonarQube a signalé une anomalie, la règle Java `S1862`, à la ligne 36 de `Catalogue.java`. La condition répétée rend le libellé « à relire » inaccessible. Une correction consisterait à définir une valeur distincte pour cette catégorie, puis à vérifier les deux cas. SonarQube n’a signalé aucun point sensible de sécurité (*Security Hotspot*) sur ce build. Ces résultats s’appliquent au code et au profil d’analyse utilisés.

Le tableau de bord signale une limite de **Community Build**. Cette édition ne recherche pas les injections critiques, dont les injections SQL et les XSS. La protection contre ces deux risques a été examinée par lecture du code du catalogue.

[Voir les captures d’exécution](README.md#exécution-du-pipeline).

## Références

- [SonarScanner pour Maven](https://docs.sonarsource.com/sonarqube-community-build/analyzing-source-code/scanners/sonarscanner-for-maven)
- [Premiers pas avec SonarQube Community Build](https://docs.sonarsource.com/sonarqube-community-build/try-out-sonarqube)
- [Jenkins dans Docker](https://www.jenkins.io/doc/book/installing/docker/)
