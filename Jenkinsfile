
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
                echo 'Code downloaded from GitHub'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Execute Test Cases') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Execution completed'
        }
    }
}
