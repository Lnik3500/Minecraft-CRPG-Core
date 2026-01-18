plugins {
    id("fabric-loom")
    `maven-publish`
}

group = property("maven_group") as String
version = property("mod_version") as String

base {
    archivesName.set(property("archives_base_name") as String)
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    // Add other maven repos here if your addon needs them (e.g., Modrinth maven, etc.)
}

dependencies {
    // Core
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings("net.fabricmc:yarn:${property("yarn_mappings")}:v2")
    modImplementation("net.fabricmc:fabric-loader:${property("loader_version")}")

    // Optional but typical for addons
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")

    // If you ever decide to use Kotlin later, add fabric-language-kotlin back intentionally.
}

java {
    // Loom 1.14 requires running Gradle with Java 21. (You can still target lower bytecode if you want.)
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }

    // Optional: include sources jar for publishing / debugging
    withSourcesJar()
}

loom {
    // Keep this minimal in a template; you can add run configs as needed.
    runs {
        named("client") {
            ideConfigGenerated(true)
        }
        named("server") {
            ideConfigGenerated(true)
        }
    }
}

// Ensure resources expand properties like version in fabric.mod.json (if you use it)
tasks.processResources {
    inputs.property("version", project.version)

    filesMatching("fabric.mod.json") {
        expand(
            mapOf(
                "version" to project.version
            )
        )
    }
}

// Java compile settings (kept conservative)
tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

// Optional publishing skeleton (safe to keep in a template; does nothing unless you configure publishing)
publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
    // repositories { } // Add destinations if/when you publish
}

