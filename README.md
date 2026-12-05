# TPPipeLine-rihabebouchaaboud

## Description
Pipeline Jenkins (Build, Run, Test) pour un projet Java simple.

## Structure du projet
- `src/main/java/maven/Hello.java` : programme Java
- `Jenkinsfile` : script du pipeline (stages Build, Run, Test)

## Environnement
- Dépôt GitHub : https://github.com/rihabbchd/TPPipeLine-rihabebouchaaboud
- Jenkins : installé en local (Windows), http://localhost:8080
- JDK : Eclipse Adoptium 25

## Captures d'exécution

### Dépôt GitHub
![Dépôt GitHub](captures/05-github-repo.png)

### Configuration du job
![Configuration](captures/02-config-job.png)

### Stages : historique des builds (#1 à #4 en échec, #5 réussi)
![Stages](captures/03-stage-view.png)

### Build #5 réussi
![Build 5](captures/03b-build-5.png)

### Console Output du build #5 (réussi)
![Console début](captures/04b-console-debut.png)
![Console fin](captures/04-console.png)

### Build #3 en échec (javac introuvable)
![Echec](captures/05-echec-javac.png)

## Difficultés rencontrées
1. `sh` n'existe pas sur Windows, remplacé par `bat` dans le Jenkinsfile.
2. `javac` introuvable par le service Jenkins (PATH différent), résolu avec `withEnv` pour ajouter le chemin du JDK.
