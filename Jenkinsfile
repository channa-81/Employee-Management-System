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
                sh '/var/lib/jenkins/tools/hudson.tasks.Maven_MavenInstallation/maven/bin/mvn clean package -DskipTest'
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
