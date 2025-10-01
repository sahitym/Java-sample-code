@Library('shared-lib@release-V1.0') _
pipeline {
  agent none
  stages {
    stage('Run Shared CI Pipeline') {
      agent { label 'Web-server' }  // this just runs the step but ciPipeline uses its own nodeLabel (optional)
      steps {
        script {
          // pass nodeLabel if you want to change the node used by ciPipeline
          ciPipeline(
            registry: '848049623459.dkr.ecr.us-east-2.amazonaws.com/java-app-demo',
            imageTag: "app-${env.BUILD_NUMBER}",
            awsCredentialsId: 'docker-registry-creds',
            sonarServerId: 'SonarQube',
            sonarTokenCredId: 'sonar_cred',
            nodeLabel: 'Web-server'   // optional - defaults to 'Web-server' if omitted
          )
        }
      }
    }
  }
}
