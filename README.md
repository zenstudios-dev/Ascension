# Ascension

[![Build](https://github.com/zenstudios-dev/Ascension/actions/workflows/build.yml/badge.svg)](https://github.com/zenstudios-dev/Ascension/actions/workflows/build.yml) [![License](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE) [![Java](https://img.shields.io/badge/Java-21%2B-orange.svg)](https://adoptium.net/)

An advanced, modular, highly customizable RPG framework for **Paper, Purpur, and Folia** Minecraft servers.

> **Status:** Phase 0 — Project Foundation (`0.1.0-SNAPSHOT`). Only the Gradle project scaffold, `ZenLib` runtime verification, and plugin lifecycle shell are implemented. All RPG gameplay systems are planned.

---

## Project Overview

Ascension is designed to serve as an extensible RPG engine rather than a collection of hardcoded gameplay mechanics. Server administrators will be able to configure skill trees, classes, races, progression curves, attributes, equipment rarities, and abilities through structured configuration files without modifying Java code, while third-party plugins can register custom mechanics via a developer API.

---

## Feature Overview: Implemented vs. Planned

### Implemented (Phase 0 Foundation)

- Gradle 9.9.4 Kotlin DSL project targeting Java 21 bytecode and Paper 1.21 API (`paper-plugin.yml`).
- Required runtime dependency declaration on `ZenLib` (`load: BEFORE`, `required: true`, `join-classpath: true`) with startup API compatibility verification (`AscensionPlugin`).
- JUnit 5 test harness, Spotless formatting, `-Xlint:all -Werror`, and GitHub Actions CI workflow.

### Planned Functionality (Not Yet Implemented)

- **Progression & Identity:** Configurable skill trees, skill points, experience sources, customizable progression curves, character classes and subclasses, playable races with configurable traits, and character respecialization.
- **Combat & Attributes:** Custom attributes and attribute scaling, critical hit chance and critical hit damage, active and passive abilities with cooldowns, prerequisites, and resource costs.
- **Equipment & Loot:** Equipment rarities and rarity modifiers, custom equipment attributes, and level/class/stat equipment requirements.
- **Player Experience:** Interactive character profile and progression GUIs.
- **Extensibility:** Public developer API for registering custom attributes, abilities, experience sources, and RPG mechanics.

---

## Compatibility

### Minecraft & Server Platform Compatibility Matrix

Ascension targets **Minecraft 1.21 through 26.4.1** on **Paper, Purpur, and Folia** (wherever published server builds exist). Spigot and CraftBukkit are unsupported.

| Minecraft Version | Required Server Java | Paper | Purpur | Folia | Testing Status |
|---|---|---|---|---|---|
| 1.21 – 26.3 | Java 21 (1.21.x) / Java 25 (26.x) | Intended | Intended | Intended (where Folia builds exist) | Unverified on live servers |
| 26.4 | Java 25 | Experimental (alpha) | Experimental | Unavailable | Unverified on live servers |
| 26.4.1 (Primary Target) | Java 25 | Experimental (`26.4.1.build.93-beta`) | Experimental | Unavailable (latest Folia is `26.3`) | Unverified on live servers |

- `folia-supported: true` is **intentionally omitted** from `paper-plugin.yml` until RPG combat, attribute, and persistence systems are implemented and verified on live Folia servers.
- Single-JAR builds emit Java 21 bytecode (`--release 21`) compiled against `paper-api:1.21-R0.1-SNAPSHOT`.

### Java Requirements

- **Runtime:** Java 21 (Minecraft 1.21.x) or Java 25 (Minecraft 26.x)
- **Build Toolchain:** JDK 21 (default) or JDK 25 (`-PbuildJava=25`)

---

## Dependencies & Optional Integrations

- **Required Runtime Dependency:** **ZenLib** (`>= 0.1.0`, installed separately in `plugins/`).
- **Planned Optional Integrations (Not Yet Implemented):**
  - Custom item plugins (Nexo, ItemsAdder)
  - PlaceholderAPI (character level, class, race, and attribute placeholders)
  - Economy providers via ZenLib (for respec or training fees)
  - Protection plugins (WorldGuard regions for PvP/ability rules)

---

## Installation

> No releases have been published yet. To run the Phase 0 foundation snapshot:

1. Build `ZenLib` and `Ascension` from source.
2. Place both `ZenLib-0.1.0-SNAPSHOT.jar` and `Ascension-0.1.0-SNAPSHOT.jar` in your server's `plugins/` folder.
3. Start the server; Ascension will verify `ZenLib` availability and log startup.

---

## Configuration

No configuration files are generated in Phase 0. Future phases will introduce modular, schema-versioned YAML registries (e.g., classes, races, skills, attributes, rarities, and progression curves) validated via ZenLib's configuration infrastructure, with safe plugin-specific reloads.

---

## Commands and Permissions

No commands or permissions are implemented in Phase 0.

---

## Building from Source & Development Setup

Ascension resolves `ZenLib` automatically via a Gradle composite build when `ZenLib` is located at `../ZenLib`:

```bash
./gradlew clean check build --no-daemon
./gradlew clean check build --no-daemon -PbuildJava=25
```

If `ZenLib` is stored elsewhere, pass `-PzenLibDir=/path/to/ZenLib`, or run `./gradlew publishToMavenLocal` inside `ZenLib`.

Output artifact: `build/libs/Ascension-0.1.0-SNAPSHOT.jar`.

---

## Developer API

A public developer API (`com.zenstudios.ascension.api`) is **planned** for registering custom attributes, abilities, experience sources, and progression hooks. No public API interfaces are published in Phase 0.

---

## Development Roadmap

- **Phase 0 — Project Foundation & Documentation (Current):** Gradle Kotlin DSL scaffold, `ZenLib` dependency wiring, unit test setup, CI workflow, and documentation.
- **Phase 1 — Core Character Model & Persistence:** Character profiles, experience/leveling engine, progression curves, async SQLite persistence via ZenLib, and pure-Java domain unit tests.
- **Phase 2 — Attributes, Classes, Races & Configuration:** Data-driven classes/subclasses, races, custom attribute scaling, critical hits, and schema-versioned YAML validation.
- **Phase 3 — Skills, Abilities & Equipment:** Configurable skill trees, skill points, respecialization, active/passive abilities with resource/cooldown mechanics, equipment rarities, and progression GUIs.
- **Phase 4 — External Integrations & Developer API:** Optional Nexo, ItemsAdder, PlaceholderAPI, and WorldGuard integrations plus the stabilized `com.zenstudios.ascension.api` contract.
- **Phase 5 — Optimization, Multi-Version & Folia Verification:** High-frequency combat event profiling, live Paper/Purpur/Folia test matrix across 1.21–26.4.1, and `1.0.0` release preparation.

---

## Known Limitations

- Phase 0 contains only the plugin foundation and `ZenLib` verification; no RPG mechanics, commands, or GUIs exist yet.
- Not yet tested on live Paper, Purpur, or Folia servers.

---

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for formatting, build, and pull request standards.

---

## License

Ascension is licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See [LICENSE](LICENSE).
