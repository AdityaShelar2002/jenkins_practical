pipeline {
    agent any

    stages {
        stage('pull') {
            steps {
                git branch: 'main', url: 'https://github.com/AdityaShelar2002/jenkins_practical.git'
            }
        }
        stage('install') {
            steps {
                echo "Installing nginx and copy index files"
                sh ''' 
                sudo apt-get install nginx -y 
                sudo systemctl start nginx
                sudo systemctl enable nginx
                sudo systemctl status nginx --no-pager
                sudo cp index.html /var/www/html/index.html 
                '''
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying..'
            }
        }
    }
}
