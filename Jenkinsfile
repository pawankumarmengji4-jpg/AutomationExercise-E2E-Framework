pipeline {
    agent any

    parameters {
        choice(name: 'SUITE',
               choices: ['testng-petstore.xml', 'testng-api.xml', 'testng.xml'],
               description: 'Select test suite to run')
        choice(name: 'ENV', choices: ['qa', 'prod'], description: 'Environment')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Test') {
            steps {
                script {
                    def cmd = "mvn clean test -DsuiteXmlFile=${params.SUITE} -Denv=${params.ENV} -Dheadless=true"
                    if (isUnix()) {
                        sh cmd
                    } else {
                        bat cmd
                    }
                }
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'reports/**', allowEmptyArchive: true
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
        }
    }
}