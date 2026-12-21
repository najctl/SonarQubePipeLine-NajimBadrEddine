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

La compilation, la réception de l’analyse et le statut du Quality Gate sont vérifiés séparément. Les résultats observés et les captures seront insérés après l’exécution.

## Références

- [SonarScanner pour Maven](https://docs.sonarsource.com/sonarqube-community-build/analyzing-source-code/scanners/sonarscanner-for-maven)
- [Premiers pas avec SonarQube Community Build](https://docs.sonarsource.com/sonarqube-community-build/try-out-sonarqube)
- [Jenkins dans Docker](https://www.jenkins.io/doc/book/installing/docker/)
