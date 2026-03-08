plugins {
    id("java")
    id("jacoco")
    id("org.sonarqube") version "4.4.1.3373"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.assertj:assertj-core:3.25.3")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    classDirectories.setFrom(files(classDirectories.files.map {
        fileTree(it) { exclude("org/example/**") }
    }))
    reports {
        html.required.set(true)
        xml.required.set(true)
        xml.outputLocation.set(file("${layout.buildDirectory.get()}/reports/jacoco/test/jacocoTestReport.xml"))
    }
}

tasks.register<Test>("testUtils") {
    useJUnitPlatform()
    filter { includeTestsMatching("util.*") }
    group = "verification"
    description = "Run only util package tests"
}

tasks.register<Test>("testAgency") {
    useJUnitPlatform()
    filter { includeTestsMatching("agency.*") }
    group = "verification"
    description = "Run only agency package tests"
}

sonar {
    properties {
        property("sonar.projectKey", "agence-de-location")
        property("sonar.projectName", "Agence de Location")
        property("sonar.host.url", "http://localhost:9000")
        property("sonar.java.source", "17")
        property("sonar.coverage.jacoco.xmlReportPaths", "${layout.buildDirectory.get()}/reports/jacoco/test/jacocoTestReport.xml")
        property("sonar.junit.reportPaths", "${layout.buildDirectory.get()}/test-results/test")
    }
}