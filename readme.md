

# AdminTools

**A Minecraft administration plugin developed by Harryruto.**

AdminTools is a Minecraft server plugin designed to simplify server moderation and administration. It provides commands for managing players, handling punishments and displaying staff ranks.

**Version:** 1.0  
**Developer:** Harryruto  
**Language:** Java

---

## Features

### Staff ranks

AdminTools supports several staff ranks:

| Rank | Permission | Display order |
|---|---|---:|
| Guide | `admintools.server.guide` | 1 |
| Moderator | `admintools.server.moderator` | 2 |
| Super Moderator | `admintools.server.supermoderator` | 3 |
| Administrator | `admintools.server.admin` | 4 |
| Developer | `admintools.server.dev` | 5 |
> [!NOTE]
> Ranks can be configured through a compatible permissions plugin.

### Player connection events

- Displays player information when they join.
- Applies the appropriate rank and display name.
- Sets the player's position in the player list.
- Handles quit messages.

### Moderation commands

| Command | Description | Permission |
|---|---|---|
| `/tempban <player> <duration> <reason>` | Temporarily bans a player. | `admintools.tempban.use` |
| `/freeze <player>` | Freezes a player. | `admintools.freeze.use` |
| `/unfreeze <player>` | Unfreezes a player. | `admintools.unfreeze.use` |
| `/dev` | Displays the plugin developer. | `admintools.dev.use` |

### Temporary bans

The `/tempban` command uses milliseconds to define the ban duration.

**Example:**

```text
/tempban Steve 60000 Cheating
```

Common durations:

| Duration | Milliseconds |
|---|---:|
| 1 second | 1,000 |
| 1 minute | 60,000 |
| 10 minutes | 600,000 |
| 1 hour | 3,600,000 |
| 1 day | 86,400,000 |
| 1 week | 604,800,000 |

### Freeze system

The `/freeze` command prevents a player from moving by setting their movement speeds to zero.

The `/unfreeze` command restores the default Minecraft movement speeds.

AdminTools also includes a disconnect-related punishment mechanism for frozen players.

### Developer command

The `/dev` command displays the developer's information:

```text
Ce plugin a été développé par Harryruto.
```

Permission required:

```text
admintools.dev.use
```

---

## Permissions

| Permission | Description |
|---|---|
| `admintools.server.guide` | Guide rank |
| `admintools.server.moderator` | Moderator rank |
| `admintools.server.supermoderator` | Super Moderator rank |
| `admintools.server.admin` | Administrator rank |
| `admintools.server.dev` | Developer rank |
| `admintools.tempban.use` | Use `/tempban` |
| `admintools.freeze.use` | Use `/freeze` |
| `admintools.unfreeze.use` | Use `/unfreeze` |
| `admintools.dev.use` | Use `/dev` |

The default permission configuration should be defined in `plugin.yml`. For example:

```yaml
permissions:
  admintools.dev.use:
    description: "Allows the player to use the developer command"
    default: op
```

---

## Project structure

```text
AdminTools/
├── src/
│   └── fr/
│       └── harryruto/
│           └── admintools/
│               ├── commands/
│               │   ├── TempBanCommand.java
│               │   ├── FreezePlayerCommand.java
│               │   ├── UnfreezePlayerCommand.java
│               │   └── DevCommand.java
│               │
│               ├── events/
│               │   ├── PlayerConnectionEvent.java
│               │   └── PlayerUnconnectEvent.java
│               │
│               └── Main.java
│
└── plugin.yml
```

---

## Installation

1. Download or compile the AdminTools project.
2. Place the generated `.jar` file in your server's `plugins` folder.
3. Restart your Minecraft server.
4. Configure the permissions using your permissions management plugin.
5. Check the server console for plugin startup messages.

---

## Dependencies

- A compatible Bukkit/Spigot-based Minecraft server.
- A permissions plugin is recommended for managing staff ranks.

---

## Developer

**AdminTools** is developed by **Harryruto**.

The project is intended to provide useful moderation and administration tools for Minecraft servers.

