# Porting Record (`26.1.2`)

Sakura candidate `v1.0.10-26.1.2-modporter.1` was generated with ModPorter `0.5.0` along `neoforge@1.21.1 -> neoforge@26.1.2` and validated as its exact packaged JAR (`Sakura-1.0.10-1.20.1.jar`).

## Provenance

| Field | Recorded Value |
| --- | --- |
| Upstream repository | https://github.com/0999312/Sakura_mod.git |
| Upstream commit | `0201301e5aa371d7f0816b1d786ca89e99936912` |
| Upstream license | MIT; preserved in `LICENSE` |
| Generator | [ModPorter v0.5.0 Developer Preview](https://github.com/CrabMods/modporter/releases/tag/v0.5.0) |
| Generator source commit | `e21c7233c1e607dc48a1f534fae3248b3d86113e` |
| Producer JAR | `modporter-0.5.0-all.jar` (`sha256: 0e032289249f1246c31a2c723b74ed24b136bf23559c771280d79bbade16ea94`) |
| Candidate JAR | `Sakura-1.0.10-1.20.1.jar` (`3,297,471` bytes; upstream filename base retained) |
| Candidate JAR SHA-256 | `446651a56ce10b246b2e279a55fbe2284c6970c8cc423c149a8ebb04db54c415` |
| Acceptance receipt SHA-256 | `b723fdc54ae5cc89f53b966ecced91404103f3a76361a53a960c94596ff6ba0e` |
| Pinned MMLib dependency | `org.crabmods.ports:mmlib-modporter-port:1.3.16-26.1.2-modporter.1` (`sha256: 1e5aade62dd5280d9da49745623dca52939c182d48d1539444ba93fe15a0ecdf`) |
| Route & stack | `neoforge@1.21.1 -> neoforge@26.1.2` (`NeoForge 26.1.2.126`, Java `25`, Gradle `9.2.1`, ModDevGradle `2.0.148`) |

## Recorded Validation (`sk-fe21c723-r1`)

| Lane | Process Starts | World Loads | Scenarios | Unknown Log Findings | Run Receipt SHA-256 |
| --- | --- | --- | --- | --- | --- |
| `server` | 1 | 1 | 2 | 0 | `2b5c7735c357b3a5686ed467838e878e1e428a7d973144982b86a8c884ab1b68` |
| `gametest` | 1 | 1 | 2 | 0 | `8057b0af1f3e2811378ab288bb9d004c5a6da533789257f82bfd12828f06ccb3` |
| `client` | 1 | 1 | 4 | 0 | `d7e7e6b08958c5aae3eb8e34410f8bee224703d1eefc2e3cc47f07046125e798` |

- `upstreamJavaFilesUnchanged`: `122`, `compiledClassEntries`: `358`, `packagedResourceEntries`: `2779`, `generatedJsonCount`: `811`.
- Datagen equivalence (`modporter.datagen-equivalence.v1`, `sha256: df887d1acfa3b10b3a391f5436c81ba55cc119b5397d0837b707ece9ec07468d`): **263** resources compared against the NeoForge `1.21.1` baseline (`loot-air-native-entry`: 1, `recipe-ingredient-holder-set`: 101, `recipe-notification-default`: 3, `recipe-result-default-count`: 71).
- Inherited dependency condition (`inherited-1211-sound-file-missing:mysterious_mountain_lib:presented_by_zaia`): reproduced dynamically against the accepted `1.21.1` baseline.

## Reproduce Generation & Build

1. Build and publish your own local MMLib `26.1.2` port into a local `--port-catalog` / Maven directory (upstream `0999312/MMLib` has no root license file and is not redistributed here).
2. Run ModPorter `0.5.0` with `--from neoforge@1.21.1 --to neoforge@26.1.2 --experimental --port-catalog <catalog.json> --add-tool-credit`.
3. To compile this branch against your local Maven directory:

```sh
./gradlew assemble -PmodporterPortMaven=/path/to/local/ports-maven --no-daemon
```

Repository sanitization removed only the benchmark `clientWorld` run block, replaced the maintainer's local Maven URL in `build.gradle` with `-PmodporterPortMaven` / `$rootDir/.modporter/ports-maven`, normalized `gradle.properties`'s `maven_loc`, and omitted internal `.modporter/` caches.
