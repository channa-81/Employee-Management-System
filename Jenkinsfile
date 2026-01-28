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
          sh 'mvn clean package'
        }
      }
    }
  }
}
        
