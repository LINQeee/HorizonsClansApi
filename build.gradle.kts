plugins {
    id("org.jetbrains.kotlin.jvm") version "1.9.24"
    `java-library`
    id("maven-publish")
}

group = "org.linqe.horizons"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

java {
    withSourcesJar()
}

dependencies {

    compileOnly("io.papermc.paper:paper-api:1.21.10-R0.1-SNAPSHOT")
}
kotlin {
    jvmToolchain(21)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
