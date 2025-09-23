pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                git url: 'https://github.com/yourusername/my-first-pipeline.git', branch: 'main'
            }
        }
        stage('Set Up Environment') {
            steps {
                sh 'python3 -m venv venv'
                sh '. venv/bin/activate && pip install -r requirements.txt'
            }
        }
        stage('Train Model') {
            steps {
                sh '. venv/bin/activate && python3 train_mnist.py'
            }
        }
        stage('Notify') {
            steps {
                echo 'Pipeline completed successfully!'
            }
        }
    }
    post {
        always {
            // Clean up virtual environment
            sh 'rm -rf venv'
        }
        success {
            archiveArtifacts artifacts: 'bestmodel.h5', allowEmptyArchive: true
        }
        failure {
            echo 'Pipeline failed. Check the logs for details.'
        }
    }
}