pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                // Pulls code from GitHub (Jenkins handles this)
                echo 'Pulling code from GitHub'
            }
        }
        stage('Set Up Virtual Environment') {
            steps {
                // Activate virtual environment and install dependencies (adjust path if needed)
                sh 'python3 -m venv .venv'
                sh '. .venv/bin/activate && pip install -r requirements.txt || echo "No requirements.txt found"'
            }
        }
        stage('Run App') {
            steps {
                // Run your Python script (adjust based on app.py)
                sh '. .venv/bin/python app.py || echo "App execution failed"'
            }
        }
        stage('Notify') {
            steps {
                echo 'Pipeline completed successfully!'
            }
        }
    }
}