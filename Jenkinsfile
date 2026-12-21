pipeline {

    agent any

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {

        stage('Verify Environment') {
            steps {
                echo 'Checking Java and Maven versions'

                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Execute Selenium Tests') {
            steps {
                echo 'Executing Login Automation Tests'

                bat 'mvn clean test -Dheadless=true'
            }
        }
    }

    post {

        always {
            echo 'Publishing Test Reports'

            junit 'target/surefire-reports/TEST-*.xml'
        }

        success {
            echo 'Automation execution completed successfully'
        }

        failure {
            echo 'Automation execution failed'
        }

        unstable {
            echo 'Build is unstable'
        }
    }
}