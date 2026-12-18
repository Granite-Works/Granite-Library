# GraniteLib

Fabric menu and layout library for Minecraft 26.3. This repository is the source of the standalone `granitelib` mod.

Granite Skills depends on GraniteLib at runtime. GraniteLib does not depend on Granite Skills.

## Requirements

- Java 25
- Minecraft 26.3
- Fabric Loader 0.20.1+
- Fabric API

## Build

```text
./gradlew build
```

Release jars:

- `granitelib-fabric/build/libs/granitelib-fabric-<version>.jar`
- `granitelib-fabric/build/libs/granitelib-fabric-<version>-sources.jar`

Install the non-sources jar as a separate Fabric mod. Do not nest it inside another mod jar.

## Independent consumer check

`:granitelib-consumer` compiles against the packaged GraniteLib jar only:

```text
./gradlew :granitelib-consumer:test
```

## Version

Current version is `granitelibVersion` in `gradle.properties`.
