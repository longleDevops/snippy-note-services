pipeline {
    agent any

    options {
        gitLabConnection('gitlab-connection')
    }

    environment {
        GITLAB_TOKEN = credentials('GITLAB_TOKEN')

    }

    stages {
        stage('Checkout') {
            steps {
                updateGitlabCommitStatus name: 'checkout', state: 'running'
                checkout scm
            }
            post {
                success {
                    updateGitlabCommitStatus name: 'checkout', state: 'success'
                }
                failure {
                    updateGitlabCommitStatus name: 'checkout', state: 'failed'
                }
            }
        }

        stage('Build') {
            steps {
                updateGitlabCommitStatus name: 'build', state: 'running'
                sh 'mvn clean package -DskipTests'
            }
            post {
                success {
                    updateGitlabCommitStatus name: 'build', state: 'success'
                }
                failure {
                    updateGitlabCommitStatus name: 'build', state: 'failed'
                }
            }
        }

        stage('Test') {
            steps {
                updateGitlabCommitStatus name: 'test', state: 'running'
                sh 'mvn test'
            }
            post {
                success {
                    updateGitlabCommitStatus name: 'test', state: 'success'
                }
                failure {
                    updateGitlabCommitStatus name: 'test', state: 'failed'
                }
            }
        }

        stage('Release') {
             steps {
                  updateGitlabCommitStatus name: 'release', state: 'running'
                  configFileProvider([configFile(fileId: 'maven-settings', variable: 'MAVEN_SETTINGS')]) {
                       sh "mvn deploy -s $MAVEN_SETTINGS -DskipTests"
                  }
             }
             post {
                 success {
                     updateGitlabCommitStatus name: 'release', state: 'success'
                 }
                 failure {
                     updateGitlabCommitStatus name: 'release', state: 'failed'
                 }
             }
        }
    }

    post {
        always {
            // Clean up workspace
            cleanWs()
        }
        success {
            // Overall pipeline success
            updateGitlabCommitStatus name: 'jenkins-pipeline', state: 'success'
        }
        failure {
            // Overall pipeline failure
            updateGitlabCommitStatus name: 'jenkins-pipeline', state: 'failed'
        }
        aborted {
            // Pipeline was aborted
            updateGitlabCommitStatus name: 'jenkins-pipeline', state: 'canceled'
        }
    }
}
