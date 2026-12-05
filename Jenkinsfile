pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Compilation du projet'
                bat 'if not exist out mkdir out'
                bat 'javac --release 8 -d out src\\main\\java\\maven\\Hello.java'
            }
        }
        stage('Run') {
            steps {
                echo 'Execution du programme'
                bat 'java -cp out maven.Hello > result.txt'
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
}
