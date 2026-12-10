pipeline {
    agent any

    tools {
        jdk 'JDK-25'
        maven 'Maven'
    }

    environment {
        DOCKER_IMAGE = 'abdulrahman1305/addition-project'
        DOCKER_EXE = 'C:\\Users\\ABDUL RAHMAN MR\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
    }

    stages {

        // Stage 1: Checkout
        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        // Stage 2: Build Java application
        stage('Build') {
            steps {
                echo 'Building Java application...'
                bat 'mvn clean package'
            }
        }

        // Stage 3: Build Docker image
        stage('Docker Build') {
            steps {
                echo 'Building Docker image...'

                bat '''
                "%DOCKER_EXE%" build -t %DOCKER_IMAGE%:latest .
                '''
            }
        }

        // Stage 4: Check Jenkins credentials
        stage('Check Docker Credentials') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {

                    powershell '''
                        Write-Host "Checking Docker username..."

                        if ($env:DOCKER_USERNAME -eq "abdulrahman1305") {
                            Write-Host "Username is correct"
                        }
                        else {
                            Write-Host "Username is incorrect"
                        }

                        Write-Host "Checking password availability..."

                        if ([string]::IsNullOrWhiteSpace($env:DOCKER_PASSWORD)) {
                            Write-Host "Password is EMPTY"
                            exit 1
                        }
                        else {
                            Write-Host "Password is available"
                        }

                        Write-Host "Password length: $($env:DOCKER_PASSWORD.Length)"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Docker image built and credential checks passed!'
        }

        failure {
            echo 'Docker pipeline failed!'
        }
    }
}
