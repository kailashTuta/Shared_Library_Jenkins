def call() {
    dependencyCheck(
        additionalArguments: '--scan ./',
        odcInstallation: 'OWASP',
        nvdCredentialsId: 'NVD_API_KEY'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )
}
