pipeline {

    agent any

    tools {
        maven 'Maven'
        jdk 'JDK21'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Bhumikams/OEE2.git',
                    credentialsId: 'github-token'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }

        stage('Run Application') {
            steps {
                sh 'java -jar target/demo-app-1.0-SNAPSHOT.jar Bhumi 85 90 88'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t bhumi3108/demo-app .'
            }
        }

        stage('Docker Run') {
            steps {
                sh 'docker run --rm bhumi3108/demo-app Chandan 75 68 82'
            }
        }
    }

    post {

    success {
        echo 'SUCCESS BLOCK EXECUTED'

        emailext(
            subject: "SUCCESS: ${JOB_NAME} #${BUILD_NUMBER}",
            body: "Build Successful!\n\nProject: ${JOB_NAME}\nBuild Number: ${BUILD_NUMBER}\nBuild URL: ${BUILD_URL}",
            to: "chetangowda212@gmail.com"
        )
    }

    failure {
        echo 'FAILURE BLOCK EXECUTED'

        emailext(
            subject: "FAILED: ${JOB_NAME} #${BUILD_NUMBER}",
            body: "Build Failed!\n\nProject: ${JOB_NAME}\nBuild Number: ${BUILD_NUMBER}\nBuild URL: ${BUILD_URL}",
            to: "chetangowda212@gmail.com"
        )
    }
}
}
