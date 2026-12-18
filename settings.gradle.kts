pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")
        gradlePluginPortal()
    }
}

rootProject.name = "GraniteLib"

include("granitelib-fabric")
include("granitelib-consumer")

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
