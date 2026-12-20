pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                withEnv(["PATH+JDK=c:\\Users\\Dell\\AppData\\Local\\Programs\\Eclipse Adoptium\\jdk-25.0.2.10-hotspot\\bin"]) {
                    echo 'Compilation du projet'
                    bat 'if not exist out mkdir out'
                    bat 'javac -d out src\\main\\java\\maven\\Hello.java'
                }
            }
        }
        stage('Run') {
            steps {
                withEnv(["PATH+JDK=c:\\Users\\Dell\\AppData\\Local\\Programs\\Eclipse Adoptium\\jdk-25.0.2.10-hotspot\\bin"]) {
                    echo 'Execution du programme'
                    bat 'java -cp out maven.Hello > result.txt'
                }
            }
        }
        stage('Test') {
            steps {
                echo 'Affichage du resultat'
                bat 'type result.txt'
                bat 'dir result.txt'
            }
        }
    }

    post {
        success {
            slackSend(channel: '#jenkins-notifications', color: 'good', tokenCredentialId: 'slack-token', botUser: true,
                message: 'SUCCES : ' + env.JOB_NAME + ' build #' + env.BUILD_NUMBER + ' ' + env.BUILD_URL)
        }
        failure {
            slackSend(channel: '#jenkins-notifications', color: 'danger', tokenCredentialId: 'slack-token', botUser: true,
                message: 'ECHEC : ' + env.JOB_NAME + ' build #' + env.BUILD_NUMBER + ' ' + env.BUILD_URL)
        }
    }
}
