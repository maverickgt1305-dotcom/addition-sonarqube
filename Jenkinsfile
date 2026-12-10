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

        // Stage 1: Checkout source code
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

        // Stage 4: Login and Push to Docker Hub
        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {

                    powershell '''
                        $docker = $env:DOCKER_EXE

                        # Docker Hub Login
                        $env:DOCKER_PASSWORD | & $docker login `
                            --username $env:DOCKER_USERNAME `
                            --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker Hub login failed"
                        }

                        Write-Host "Docker Hub login successful!"

                        # Push Docker Image
                        & $docker push "$env:DOCKER_IMAGE`:latest"

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker image push failed"
                        }

                        Write-Host "Docker image pushed successfully!"

                        # Logout
                        & $docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Docker image pushed to Docker Hub!'
        }

        failure {
            echo 'FAILURE: Docker pipeline failed!'
        }
    }
}
