// Chap4-SonarQube-nomprenom-classe : GIT -> COMPILATION -> ANALYSIS
pipeline {
    agent any
    stages {
        stage('GIT') {
            steps {
                git branch: 'master', url: 'https://github.com/oumeyma-radhouani/timesheet-project.git'
            }
        }
        stage('COMPILATION') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('ANALYSIS') {
            steps {
                // Jenkins credential (Secret text) holding the SonarQube token
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token=$SONAR_TOKEN'
                }
            }
        }
    }
}
