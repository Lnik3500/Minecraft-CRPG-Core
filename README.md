# Minecraft Modding Template (Fabric + Java)

A clean Gradle starter for building a generic Minecraft mod with Fabric and Java.

## Project layout

```
.
├── build.gradle.kts
├── gradle.properties
├── gradle/
│   └── wrapper/
├── settings.gradle.kts
├── src/
│   └── main/
│       ├── java/
│       └── resources/
└── README.md
```

## Creating a new mod from this template

1. Update `gradle.properties` with your `maven_group`, `archives_base_name`, and `mod_version`.
2. Update `src/main/resources/fabric.mod.json` with your mod id, name, and author details.
3. Rename the package and class in `src/main/java/com/example/examplemod/ExampleMod.java`.
4. Run `./gradlew tasks` to confirm the project is wired correctly.

## Notes

- This template intentionally avoids generated folders (`.gradle/`, `build/`, `run/`, IDE files).
- The Gradle wrapper is included so builds are reproducible. If the wrapper JAR is missing, run `./gradlew wrapper --gradle-version 9.2.0` to regenerate it locally.
- `gradle init` is for creating brand-new projects; this template already includes the Gradle configuration, so use `./gradlew` instead of `gradle init`.

## Codex version/build verification checklist (new projects)

When creating a new mod from this template, check these files to ensure your versions line up and the Gradle build will succeed:

- `gradle.properties`
  - `minecraft_version` must match the target game version.
  - `yarn_mappings`, `loader_version`, and `fabric_api_version` should be compatible with that Minecraft version.
  - Confirm `mod_version`, `maven_group`, and `archives_base_name` are set for the project.
- `settings.gradle.kts`
  - `fabric-loom` plugin version should support the target Minecraft version and your installed Java.
  - `rootProject.name` should match your mod/addon name.
- `build.gradle.kts`
  - `minecraft`, `yarn`, `fabric-loader`, and `fabric-api` dependencies should align with `gradle.properties`.
  - Java toolchain should match the required Java version for the loom plugin (currently Java 21).
- `src/main/resources/fabric.mod.json`
  - `id` and `entrypoints` should match your package/class names.
  - `depends.minecraft`, `depends.fabricloader`, and `depends.fabric` should match your target versions.
- `gradle/wrapper/gradle-wrapper.properties`
  - Gradle distribution version should be compatible with the loom plugin used by the project.
