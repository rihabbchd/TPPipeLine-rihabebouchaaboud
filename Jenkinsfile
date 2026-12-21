pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                withEnv(["PATH+JDK=c:\\Users\\Dell\\AppData\\Local\\Programs\\Eclipse Adoptium\\jdk-25.0.2.10-hotspot\\bin"]) {
                    echo 'Compilation du projet'
                    bat 'if not exist out mkdir out'
                    bat 'dir /s /b src\\main\\java\\*.java > sources.txt'
                    bat 'javac --release 17 -d out @sources.txt'
                }
            }
        }
        stage('SonarQube Analysis') {
            steps {
                script {
                    def scannerHome = tool 'sonar-scanner'
                    withSonarQubeEnv('SonarQube') {
                        withEnv(["PATH+JDK=c:\\Users\\Dell\\AppData\\Local\\Programs\\Eclipse Adoptium\\jdk-25.0.2.10-hotspot\\bin"]) {
                            bat "\"${scannerHome}\\bin\\sonar-scanner.bat\" -Dsonar.projectKey=SonarQubePipeLine-rihabebouchaaboud -Dsonar.sources=src -Dsonar.java.binaries=out"
                        }
                    }
                }
            }
        }
    }
}
