pluginManagement {
    plugins {
        id("fabric-loom") version "1.14.10"
    }
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
    }
}

rootProject.name = "cobblemon-addon-template"
