

pipeline {
    agent any
environment
 {
                // Add System32 to the PATH for the current job/stage
                PATH = "C:\\Windows\\System32;${env.PATH}" 
 }
    tools {
        jdk 'JAVA_HOME'             // This must match the name configured in Jenkins global settings
        maven 'maven_3'
    }

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/kanchanraju2015/springboot-jenkinsfile-test.git'
            }
        }

        stage('Build') {
            steps {
             bat "mvn clean install"
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        success {
            echo 'Build and tests completed successfully!'
        }
        failure {
            echo 'Build failed. Please check the logs.'
        }
    }
}