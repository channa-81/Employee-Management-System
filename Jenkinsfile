pipeline {
  agent any
  tools{
    maven 'maven'
  }

  stages{
    stage("checkout") {
      steps {
        git branch: 'master', url: 'https://github.com/channa-81/Employee-Management-System.git'
      }
    }

    stage("Build") {
      steps {
        script {
          sh "mvn clean package -DskipTests"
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
        
