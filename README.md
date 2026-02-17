# EZFindPlayer

EZFindPlayer is a lightweight Paper plugin for Minecraft 1.21.x that lets players (or console) quickly check whether another player is online and which world they are currently in.

## Features

- `/findplayer <player>` command
- `/fp <player>` alias
- Works from both players and console
- Online-only lookup (no offline scan)
- Case-insensitive tab completion for online player names
- Permission node: `ezfindplayer.use` (default: true)
- Colorized configurable-style message constants

## Requirements

- Java 21
- Paper 1.21.x
- Maven 3.9+

## Build

```bash
mvn clean package
```

The plugin JAR will be created in `target/`.

## Usage

- `/findplayer <player>`
- `/fp <player>`

### Responses

- Success: `Player <name> is currently in world <world>`
- Offline: `Player <name> is not online.`
- Invalid syntax: usage message
- `console` as target: blocked with a specific message

## Permission

```text
ezfindplayer.use
```

Default: `true`

## CI/CD

GitHub Actions workflow is provided at `.github/workflows/build.yml` and will:

- Build on pushes to `main`
- Build on tags matching `v*`
- Upload built JAR artifact
- Create a GitHub release and attach JAR on tag pushes
