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
        stage('Start Grid') {
            when {
                expression { params.SUITE == 'testng.xml' }
            }
            steps {
                bat 'docker compose up -d --scale chrome=3'
                powershell '''
                    $ready = $false
                    for ($i = 0; $i -lt 30; $i++) {
                        try {
                            $r = Invoke-RestMethod http://localhost:4444/status
                            if ($r.value.ready) { $ready = $true; break }
                        } catch {}
                        Start-Sleep -Seconds 2
                    }
                    if (-not $ready) { throw "Grid ready nahi hua" }
                '''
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
            bat script: 'docker compose down', returnStatus: true
        }
    }
}