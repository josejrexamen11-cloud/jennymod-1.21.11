# Jenny Companion — Fabric 1.21.11

A Fabric-based, non-explicit companion NPC project targeting Minecraft Java 1.21.11.

## Build

Requirements: JDK 21 and an internet connection.

```bash
gradle build
```

The compiled mod JAR is written to `build/libs/`.

A GitHub Actions workflow builds the project on pushes to `main` and uploads the JAR as a workflow artifact.

## Current implementation

- Fabric 1.21.11 project and CI build pipeline
- Registered Jenny NPC entity
- Initial player-model renderer
- Basic interaction response

The renderer currently uses the vanilla Steve texture as a temporary placeholder. Custom character assets, animations, spawning, and companion behavior are not implemented yet.
