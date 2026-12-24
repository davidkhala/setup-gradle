# Setup Gradle
Setup Java (default 25) and Gradle without pre-requisite

## Inputs
| Input | Default | Description |
|---|---|---|
| `java-version` | `25` | JDK version passed to `actions/setup-java` |
| `java-distro` | `liberica` | JDK distribution |
| `gradle-version` | `current` | `current`, `wrapper`, or an explicit version |
| `working-directory` | `.` | Directory of the Gradle project |
| `tasks` | `build` | Space-separated Gradle tasks; empty string skips running Gradle |
| `init` | `auto` | `auto` runs `gradle init` only if no build/settings file exists; `true` / `false` force |

## Usage
```yaml
on: push
jobs:
  gradle:
    strategy:
      matrix:
        os: [ubuntu-latest, windows-latest, macos-latest]
    runs-on: ${{ matrix.os }}
    steps:
    - uses: davidkhala/setup-gradle@main
```

Gradle project in a subdirectory:
```yaml
    steps:
    - uses: actions/checkout@main
    - uses: davidkhala/setup-gradle@main
      with:
        working-directory: app
        tasks: 'spotlessCheck test'
```

Environment setup only (no Gradle run):
```yaml
    - uses: davidkhala/setup-gradle@main
      with:
        tasks: ''
```
