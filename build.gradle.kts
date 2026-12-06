plugins {
    kotlin("jvm") version "2.4.21"
}

group = "nl.daandvl"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter-params")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}