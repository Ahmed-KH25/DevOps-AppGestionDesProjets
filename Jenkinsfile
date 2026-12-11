pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'M3'
    }

    // Declenchement automatique a chaque push GitHub (webhook)
    triggers {
        githubPush()
    }

    environment {
        DOCKERHUB_USER = 'ahmedkh26'
        BACKEND_IMAGE  = "${DOCKERHUB_USER}/projets-backend"
        FRONTEND_IMAGE = "${DOCKERHUB_USER}/projets-frontend"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Tests backend') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean verify'
                }
            }
            post {
                always {
                    junit 'backend/target/surefire-reports/*.xml'
                    archiveArtifacts artifacts: 'backend/target/site/jacoco/**', allowEmptyArchive: true
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${BACKEND_IMAGE}:${BUILD_NUMBER} -t ${BACKEND_IMAGE}:latest ./backend"
                sh "docker build -t ${FRONTEND_IMAGE}:${BUILD_NUMBER} -t ${FRONTEND_IMAGE}:latest ./frontend"
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                 usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh "docker push ${BACKEND_IMAGE}:${BUILD_NUMBER}"
                    sh "docker push ${BACKEND_IMAGE}:latest"
                    sh "docker push ${FRONTEND_IMAGE}:${BUILD_NUMBER}"
                    sh "docker push ${FRONTEND_IMAGE}:latest"
                }
            }
        }

        stage('Deploy Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/'
                sh "kubectl set image deployment/backend backend=${BACKEND_IMAGE}:${BUILD_NUMBER}"
                sh "kubectl set image deployment/frontend frontend=${FRONTEND_IMAGE}:${BUILD_NUMBER}"
                sh 'kubectl rollout status deployment/backend --timeout=300s'
                sh 'kubectl rollout status deployment/frontend --timeout=120s'
            }
        }

        stage('Verification deploiement') {
            steps {
                sh 'kubectl get deployments,pods,svc'
                sh 'kubectl exec deploy/frontend -- wget -qO- http://backend:8080/projet/all'
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
    }
}
