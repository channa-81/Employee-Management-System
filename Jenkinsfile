pipeline {
    agent any

    environment {
        // Define environment variables if needed
        MAVEN_HOME = "/usr/share/maven"  // Change to your Maven installation path
    }

    tools {
        maven 'Maven 3.8.8' // Define Maven installation name from Jenkins Global Tool Configuration
        jdk 'JDK 17'         // Define JDK installation name from Jenkins Global Tool Configuration
    }

    stages {

        stage('Checkout') {
            steps {
                // Checkout code from Git repository
                git branch: 'main', url: 'https://github.com/your-repo/spring-boot-project.git'
            }
        }

        stage('Build') {
            steps {
                // Clean and build the Spring Boot project JAR using Maven
                script {
                    sh "${MAVEN_HOME}/bin/mvn clean package -DskipTests"
                }
            }
        }

        stage('Archive JAR') {
            steps {
                // Archive the built JAR for later use or deployment
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Post-Build') {
            steps {
                // Optional: Print a success message
                echo 'Spring Boot JAR build completed successfully!'
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully.'
        }
        failure {
            echo 'Pipeline failed. Check the logs for details.'
        }
    }
}
