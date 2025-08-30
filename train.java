pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo "Building the project..."
                bat 'echo This is a dummy build artifact > build.txt'
            }
        }

        stage('Test') {
            steps {
                echo "Running tests..."
                bat 'echo All tests passed! > test-results.txt'
            }
        }

        stage('Archive') {
            steps {
                echo "Archiving build artifact..."
                archiveArtifacts artifacts: 'build.txt', fingerprint: true
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully!"
        }
        failure {
            echo "Pipeline failed. Check logs."
        }
    }
}
