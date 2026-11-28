import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.4.20"
    `java-library`
    `maven-publish`
}

group = "dev.versatia"
version = "0.0.1"

// Only the Paper API (items, players, inventories and Adventure); plugins have VersatiaAPI and Paper on their classpath already
dependencies {
    compileOnlyApi("io.papermc.paper:paper-api:26.3.build.241-stable")
    api(kotlin("stdlib"))
}

// Paper 26.3 requires Java 25
java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_25)
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "VersatiaModule-ItemViews"
            from(components["java"])
        }
    }
}
