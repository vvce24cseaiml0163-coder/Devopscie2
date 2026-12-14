pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.9'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/vvce24cseaiml0163-coder/Devopscie2.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv(
                    installationName: 'SonarQube',
                    credentialsId: 'sonar-token'
                ) {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=devopscie2 -Dsonar.host.url=http://localhost:9000'
                }
            }
        }
    }
}
