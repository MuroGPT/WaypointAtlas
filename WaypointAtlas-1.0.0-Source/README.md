# WaypointAtlas

Personal named waypoints with asynchronous teleportation. A standalone MBY Tech Java portfolio project.

## Features
- Personal named, bounded waypoints per UUID, persisted across restarts.
- Region-owned destination checks and asynchronous teleport, with cooldown and in-flight guard.
- Unloaded destination chunks are refused to avoid synchronous chunk loading. Basic obstruction check only: does not guarantee all hazards are absent, or prevent a block change after the check.

## Installation
- Java 21; Folia 1.21.8 API target. Paper 1.21.8 is an additional intended target, not yet runtime-tested.
- Drop the release JAR into plugins/ and restart. Edit config.yml while stopped.
- Build from source: `mvn clean verify`. No other plugins required.

## Commands
`/atlas [set <name>|go <name>|delete <name>|list]`

Permissions: `atlas.use` (default: true); `atlas.admin` (operators).
Data snapshots are saved asynchronously every 15 seconds and on shutdown. Back up the plugin directory; an unclean shutdown can lose recent activity.

## Verification
Compiled against Folia 1.21.8 API; see portfolio test report. Runtime smoke testing on a staging server is still required. This is an initial release, not a production performance or compatibility guarantee.

## License
MIT.
