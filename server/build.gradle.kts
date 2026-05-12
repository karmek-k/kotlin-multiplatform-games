plugins {
    id("java-library")
    alias(libs.plugins.jetbrainsKotlinJvm)

    id("application")
    alias(libs.plugins.serialization)
}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }

    dependencies {
        val ktor_version = "3.4.1"

        implementation("io.ktor:ktor-server-core-jvm:${ktor_version}")
        implementation("io.ktor:ktor-server-netty-jvm:${ktor_version}")
        implementation("io.ktor:ktor-server-content-negotiation-jvm:${ktor_version}")
        implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:${ktor_version}")
        implementation("io.ktor:ktor-server-di:${ktor_version}")
        implementation(libs.exposed.core)
        implementation(libs.exposed.jdbc)
        implementation(libs.sqlite.jdbc)
    }
}
application {
    mainClass.set("pl.karmekk.server.ServerKt")
}
