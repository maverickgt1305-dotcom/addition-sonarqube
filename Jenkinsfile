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

        stage('Check Docker Credentials') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    powershell '''
                        $password = $env:DOCKER_PASSWORD
                        $bytes = [System.Text.Encoding]::UTF8.GetBytes($password)
                        $sha = [System.Security.Cryptography.SHA256]::Create()
                        $hashBytes = $sha.ComputeHash($bytes)
                        $hash = [BitConverter]::ToString($hashBytes).Replace("-", "")

                        Write-Host "Username: $env:DOCKER_USERNAME"
                        Write-Host "Password length: $($password.Length)"
                        Write-Host "Password SHA256: $hash"

                        $sha.Dispose()
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'BUILD SUCCESSFUL: Credentials checked.'
        }

        failure {
            echo 'BUILD FAILED: Check the console output.'
        }
    }
}
