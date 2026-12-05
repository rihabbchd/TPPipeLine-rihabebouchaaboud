pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Compilation du projet'
                sh 'mkdir -p out'
                sh 'javac -d out src/main/java/maven/Hello.java'
            }
        }
        stage('Run') {
            steps {
                echo 'Execution du programme'
                sh 'java -cp out maven.Hello > result.txt'
            }
        }
        stage('Test') {
            steps {
                echo 'Affichage du resultat'
                sh 'cat result.txt'
                sh 'ls -l result.txt'
            }
        }
    }
}
