
def call(Map config = [:]) {

    pipeline {
        agent any

        stages {

            stage('Git Checkout') {
                steps {
                    git branch: config.branch,
                        url: config.gitUrl
                }
            }

            stage('Build') {
                steps {
                    sh 'mvn clean package'
                }
            }

            stage('Test') {
                steps {
                    sh 'mvn test'
                }
            }

        }

        post {
            success {
                echo 'Pipeline completed successfully!'
            }

            failure {
                echo 'Pipeline failed!'
            }

            always {
                echo 'Pipeline execution completed.'
            }
        }
    }
}
