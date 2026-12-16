
<div align="center">

![WaypointAtlas](https://capsule-render.vercel.app/api?type=waving&color=0:022c22,50:059669,100:0891b2&height=250&section=header&text=WaypointAtlas&fontSize=60&fontColor=ffffff&desc=Navigation%20%26%20Teleportation&descAlignY=70)

# 🌍 WaypointAtlas

### Discover. Save. Teleport.

**Minecraft Personal Waypoint & Navigation System**

**Developed with ☕ by MBY Tech**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.8-62B47A?style=for-the-badge)
![Folia](https://img.shields.io/badge/Folia-API-7C3AED?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-1.0.0-059669?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-EAB308?style=for-the-badge)
![Tests](https://img.shields.io/badge/Unit_Tests-3%2F3_Passed-22C55E?style=for-the-badge)

[![Download](https://img.shields.io/badge/DOWNLOAD-059669?style=for-the-badge&logo=github)](../../releases)
[![Source](https://img.shields.io/badge/SOURCE_CODE-181717?style=for-the-badge&logo=github)](../../)
[![Issues](https://img.shields.io/badge/REPORT_BUG-DC2626?style=for-the-badge&logo=github)](../../issues)

</div>

---

## 📖 Overview

**WaypointAtlas** is a personal waypoint management
plugin built with Java 21 and the Folia API.

Save important locations, manage named waypoints
and teleport using asynchronous teleportation.

## 🚀 Features

| Feature | Description |
|---|---|
| 🌍 Waypoints | Personal named locations |
| ⚡ Teleportation | Asynchronous teleport operations |
| 🛡️ Safety | Basic destination obstruction checks |
| ⏳ Cooldown | Configurable teleport cooldown |
| 🔒 Protection | Concurrent teleport request guard |
| 👤 Profiles | UUID-based waypoint ownership |
| 💾 Storage | Persistent waypoint data |
| 📍 Coordinates | World, position and orientation |
| 🧵 Scheduling | Region-aware destination checks |
| ⚙️ Configuration | Customizable waypoint limits |
| 📦 Standalone | No additional plugins required |

## 🏗️ Architecture

```mermaid
flowchart TD
    A[Player Command] --> B[Waypoint Manager]
    B --> C[Persistent Store]
    B --> D[Cooldown Validation]
    D --> E[Region Scheduler]
    E --> F[Destination Safety Check]
    F --> G[Entity Scheduler]
    G --> H[Async Teleportation]
```

## 🎮 Commands

| Command | Description |
|---|---|
| `/atlas` | List personal waypoints |
| `/atlas set <name>` | Create a waypoint |
| `/atlas go <name>` | Teleport to a waypoint |
| `/atlas delete <name>` | Delete a waypoint |
| `/atlas list` | List your waypoints |

## 🔐 Permissions

| Permission | Default |
|---|---|
| `atlas.use` | Everyone |

## ⚙️ Configuration

```yaml
max-waypoints: 8
cooldown-seconds: 15
```

## 📥 Installation

1. Install Java 21.
2. Download WaypointAtlas from Releases.
3. Move the JAR into the plugins folder.
4. Start your Folia 1.21.8 server.
5. Run `/atlas set home`.

## 🛠️ Technologies

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven)
![JUnit](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=for-the-badge&logo=githubactions)

## 🔨 Build

```bash
mvn clean verify
```

## 🧪 Verification

- ✅ Java 21 compilation
- ✅ JAR integrity
- ✅ 3/3 storage unit tests passed
- ✅ Folia plugin discovery
- ⏳ In-game integration testing
- ⏳ Production load testing

## ⚠️ Current Limitations

- Destinations in unloaded chunks are rejected.
- Basic safety checks do not cover every hazard.
- Recent data may be lost after unexpected shutdowns.
- Full production compatibility is not yet verified.

## 🗺️ Roadmap

- [ ] Interactive waypoint GUI
- [ ] Public waypoints
- [ ] Waypoint sharing
- [ ] Favorite locations
- [ ] Waypoint categories
- [ ] Teleport animations
- [ ] Teleport request system
- [ ] Compass navigation
- [ ] BossBar navigation
- [ ] SQLite and MySQL support
- [ ] Multi-server teleportation
- [ ] Developer API

## 📄 License

Distributed under the MIT License.
See [LICENSE](LICENSE).

---

<div align="center">

### 👨‍💻 MBY Tech

**Java Development • Navigation Systems • Minecraft Plugins**

⭐ Star this repository if you find it useful!

![Footer](https://capsule-render.vercel.app/api?type=waving&color=0:022c22,50:059669,100:0891b2&height=120&section=footer)

</div>
