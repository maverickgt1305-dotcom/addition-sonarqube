pipeline {
    agent any

    tools {
        jdk 'JDK-25'
        maven 'Maven'
    }

    environment {
        DOCKER_REPO   = 'abdulrahman1305/addition-project'
        DOCKER_EXE    = 'C:\\Users\\ABDUL RAHMAN MR\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
        DOCKER_CONFIG = "${WORKSPACE}\\.docker"
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Maven Build and Test') {
            steps { bat 'mvn clean package' }
            post {
                always { junit '**/target/surefire-reports/*.xml' }
            }
        }

        stage('Docker Image Build') {
            steps {
                bat '"%DOCKER_EXE%" build -t %DOCKER_REPO%:%BUILD_NUMBER% -t %DOCKER_REPO%:latest .'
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
                        New-Item -ItemType Directory -Force -Path $env:DOCKER_CONFIG | Out-Null
                    
                        $user = $env:DOCKER_USERNAME.Trim()
                        $pass = $env:DOCKER_PASSWORD.Trim()
                        Write-Host "User: [$user]  Length: $($pass.Length)  Starts: $($pass.Substring(0,9))  Ends: $($pass.Substring($pass.Length-4))"
                    
                        $pass | & $env:DOCKER_EXE login --username $user --password-stdin
                        if ($LASTEXITCODE -ne 0) { throw "Docker Hub login failed" }
                    
                        & $env:DOCKER_EXE push "${env:DOCKER_REPO}:${env:BUILD_NUMBER}"
                        if ($LASTEXITCODE -ne 0) { throw "Push of build-number tag failed" }
                    
                        & $env:DOCKER_EXE push "${env:DOCKER_REPO}:latest"
                        if ($LASTEXITCODE -ne 0) { throw "Push of latest tag failed" }
                    
                        Write-Host "Both images pushed successfully"
                    '''
                }
            }
            post {
                always { bat '"%DOCKER_EXE%" logout' }
            }
        }
    }

    post {
        success { echo 'SUCCESS: Docker images pushed to Docker Hub!' }
        failure { echo 'FAILURE: Check Console Output.' }
    }
}
