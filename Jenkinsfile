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

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application...'
                bat 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image...'
                bat '"%DOCKER_EXE%" build -t %DOCKER_IMAGE%:latest .'
            }
        }

        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {

                    powershell '''
                        $docker = $env:DOCKER_EXE
                        $username = $env:DOCKER_USERNAME.Trim()
                        $password = $env:DOCKER_PASSWORD.Trim()

                        Write-Host "Logging in to Docker Hub..."

                        $password | & $docker login --username $username --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker Hub login failed"
                        }

                        Write-Host "Docker Hub login successful!"

                        Write-Host "Pushing Docker image..."

                        & $docker push "$env:DOCKER_IMAGE`:latest"

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker image push failed"
                        }

                        Write-Host "Docker image pushed successfully!"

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
