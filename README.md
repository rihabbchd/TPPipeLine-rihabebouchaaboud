# TP JenkinsPipeLine

Pipeline Jenkins (Jenkins dans Docker) avec un agent Docker `my-maven-git:latest` et Maven.

## Stages
1. **Checkout** : clone de https://github.com/simoks/java-maven
2. **Build** : `mvn clean test package` puis `java -jar target/maven-1.1.1-SNAPSHOT.jar`

## Captures
### Configuration du job
![config](captures/docker-config.png)
### Build #1 en échec (nom du jar : 0.0.1 au lieu de 1.1.1)
![echec](captures/docker-build1-echec.png)
### Build #2 réussi
![status](captures/docker-build2-status.png)
![console](captures/docker-build2-console-debut.png)
![success](captures/docker-build2-success.png)

Détails dans `rapport.pdf`.
