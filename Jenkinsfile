pipeline {

    agent any

    stages {

        stage('Clone Repository') {
            steps {
                echo 'Cloning Repository...'
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('Generate Reports') {
            steps {
                echo 'Extent Report Generated'
            }
        }
    }

    post {

        always {

            publishHTML([

                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,

                reportDir: 'ExtentReport',
                reportFiles: 'ExtentReport.html',
                reportName: 'API Automation Report'

            ])
        }
        
        success {
    		emailext (
        		subject: "API Automation Build Success",
        		body: "Build completed successfully.",
        		to: "mani.mailme@gmail.com"
    )
}

		failure {
    		emailext (
        		subject: "API Automation Build Failed",
        		body: "Build failed. Please check Jenkins.",
        		to: "mani.mailme@gmail.com"
    )
}
    }
}