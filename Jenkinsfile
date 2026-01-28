pipeline {
    agent any

    environment {
        // Define environment variables if needed
        MAVEN_HOME = "/usr/share/maven"  // Change to your Maven installation path
    }

    tools {
        maven 'maven' // Define Maven installation name from Jenkins Global Tool Configuration
    }

    stages {

        stage('Checkout') {
            steps {
                // Checkout code from Git repository
                git branch: 'master', url: 'https://github.com/channa-81/Employee-Management-System.git'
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
