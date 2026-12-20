# SlackPipeLine-rihabebouchaaboud

## Description
Pipeline Jenkins (Build, Run, Test) pour un projet Java simple, avec une notification Slack à la fin de chaque build.

## Environnement
- Dépôt : https://github.com/rihabbchd/TPPipeLine-rihabebouchaaboud (branche `SlackPipeLine-rihabebouchaaboud`)
- Jenkins local (Windows), plugin Slack Notification
- Slack : workspace `emsi-devops`, canal `#jenkins-notifications`

## Captures d'exécution

### Bot Jenkins dans le canal Slack
![Bot](captures/slack-01-bot-channel.png)

### Plugin Slack Notification installé
![Plugin](captures/slack-02-plugin.png)

### Configuration Slack dans Jenkins (Test Connection : Success)
![Config Slack](captures/slack-03-config-jenkins.png)

### Message de test reçu dans Slack
![Message test](captures/slack-03b-message-test.png)

### Push de la branche sur GitHub
![Push](captures/slack-04b-git-push-branche.png)

### Configuration du job Jenkins (branche Slack)
![Config job](captures/slack-04-config-job.png)

### Jenkinsfile sur la branche
![Jenkinsfile](captures/slack-09-github-jenkinsfile.png)

### Premier build : message sans numéro de build
![Sans numero](captures/slack-05a-message-sans-numero.png)

### Build #2 réussi après correction du message
![Build 2](captures/slack-05b-build-2-succes.png)
![Console 2](captures/slack-05c-console-build-2.png)

### Build #5 en échec (test volontaire)
![Build 5](captures/slack-06-build-5-echec.png)
![Console 5](captures/slack-07-console-echec.png)

### Build #6 réussi après correction
![Build 6](captures/slack-05-build-6-succes.png)

### Messages dans le canal Slack (SUCCES et ECHEC)
![Canal Slack](captures/slack-08-canal-slack.png)

## Rapport
Voir `rapport-slack.pdf`.

## Difficultés rencontrées
1. L'application Slack de départ avait trop peu de droits : mise à jour du manifest puis réinstallation.
2. Les variables `${env.BUILD_NUMBER}` ont été supprimées par PowerShell : messages réécrits avec des concaténations.
3. Le token Slack est stocké uniquement dans les credentials Jenkins.
