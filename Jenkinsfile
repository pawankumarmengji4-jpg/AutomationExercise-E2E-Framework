pipeline {
    agent any

    parameters {
        choice(name: 'SUITE', choices: ['testng-petstore.xml', 'testng-api.xml', 'testng.xml'], description: 'Select test suite to run')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Test') {
            steps {
                bat "mvn clean test -DsuiteXmlFile=${params.SUITE}"
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'reports/**', allowEmptyArchive: true
        }
    }
}