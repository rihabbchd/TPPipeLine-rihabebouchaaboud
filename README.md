# SonarQubePipeLine-rihabebouchaaboud

## Description
Analyse SAST d'un projet Java contenant des vulnérabilités volontaires, avec SonarQube (dans Docker) lancée depuis un pipeline Jenkins.

## Contenu
- `src/main/java/vuln/VulnerableApp.java` : projet avec vulnérabilités volontaires (injection SQL, MD5, mot de passe en dur, ...)
- `Jenkinsfile` : stages Build (javac) et SonarQube Analysis (sonar-scanner)
- `rapport-sonar.pdf` : rapport

## Environnement
- SonarQube Community Build dans Docker : `docker run -d --name sonarqube -e SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true -p 9001:9000 sonarqube:community` (le port 9000 était déjà utilisé)
- Jenkins 2.580.2 local (Windows), plugin SonarQube Scanner for Jenkins 2.19.1
- Dépôt : https://github.com/rihabbchd/TPPipeLine-rihabebouchaaboud (branche `SonarQubePipeLine-rihabebouchaaboud`)

## Captures d'exécution

### Installation de SonarQube avec Docker
Le premier `docker run` échoue : port 9000 déjà utilisé.
![Port occupé](captures/sonar-01-port-occupe.png)
![Netstat](captures/sonar-02-netstat.png)

Relance sur le port 9001 :
![Logs](captures/sonar-03-logs-sonarqube.png)
![Accueil SonarQube](captures/sonar-04-accueil-sonarqube.png)
![Token](captures/sonar-05-token.png)

### Configuration de Jenkins
![Plugin](captures/sonar-07b-plugin.png)
![Serveur SonarQube](captures/sonar-06-config-serveur-jenkins.png)
![Outil scanner](captures/sonar-07-config-outil-scanner.png)
![Config job](captures/sonar-08-config-job.png)

### Code sur GitHub
![Commit GitHub](captures/sonar-15-github-commit.png)

### Exécution du pipeline (build #1)
![Build 1](captures/sonar-09-build-1.png)
![Console](captures/sonar-10-console-fin.png)
![Quality Gate](captures/sonar-11-job-quality-gate.png)

### Résultats dans SonarQube
![Projet](captures/sonar-12-projet.png)
![Issues](captures/sonar-14-issues.png)

SonarQube détecte 2 issues de sécurité dans `VulnerableApp.java` : algorithme de hachage faible (MD5, High) et requête SQL formatée dynamiquement (Medium).

## Rapport
Voir `rapport-sonar.pdf`.
