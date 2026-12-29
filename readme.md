# AdminTools

**A Minecraft administration plugin developed by Harryruto.**

AdminTools is a Minecraft server administration and moderation plugin developed in Java. It provides staff rank management, player connection messages, temporary bans and player freezing tools.

The goal is to make everyday server administration easier with a simple set of moderation commands.

## General Information

| Information | Value |
|---|---|
| Name | AdminTools |
| Version | 1.3 |
| Developer | Harryruto |
| Language | Java |
| API | Bukkit / Spigot |

## Features

### Staff Rank System

AdminTools automatically identifies staff members through their permissions and assigns them a custom prefix.

Available ranks:

| Rank | Permission | Display order |
|---|---|---:|
| Administrator | `admintools.server.admin` | 5 |
| Developer | `admintools.server.dev` | 4 |
| Super Moderator | `admintools.server.supermoderator` | 3 |
| Moderator | `admintools.server.moderator` | 2 |
| Guide | `admintools.server.guide` | 1 |
| Player | No permission required | Default |

Each rank has a custom prefix displayed in the player list and in the player's display name.

### Player Connection System

When a player joins the server, AdminTools automatically:

- Detects their staff rank.
- Sets their display name and player list name.
- Assigns their position in the player list.
- Displays a personalized welcome message.
- Displays additional information to administrators.
- Announces the player's arrival to the server.

### Player Disconnection System

When a player leaves the server:

- A personalized departure message is displayed.
- The plugin checks whether the player was frozen.
- A player disconnecting while frozen receives a seven-day ban.

### Moderation System

AdminTools includes several commands to help moderators manage players.

#### Temporary Ban

The `/tempban` command allows staff members to temporarily ban a player.

**Syntax:**
```text
/tempban <player> <duration_ms> <reason>
```

**Example:**
```text
/tempban Steve 60000 Cheating
```

The duration is expressed in milliseconds.

| Duration | Milliseconds |
|---|---:|
| 1 second | 1,000 |
| 1 minute | 60,000 |
| 10 minutes | 600,000 |
| 1 hour | 3,600,000 |
| 1 day | 86,400,000 |
| 1 week | 604,800,000 |

The player receives a customized ban message containing the reason and the expiration date.

#### Freeze

The `/freeze` command prevents a player from moving by setting their walking and flying speeds to zero.

**Syntax:**
```text
/freeze <player>
```

If a frozen player disconnects, AdminTools automatically applies a seven-day ban.

#### Unfreeze

The `/unfreeze` command restores the player's default walking and flying speeds.

**Syntax:**
```text
/unfreeze <player>
```

### Plugin Information

The `/adtinfos` command displays basic information about AdminTools directly in the Minecraft chat.

**Syntax:**
```text
/adtinfos
```

The information displayed includes:
- Plugin name.
- Plugin version.
- Developer name.

## Commands

| Command | Description | Permission |
|---|---|---|
| `/tempban <player> <duration_ms> <reason>` | Temporarily bans a player | `admintools.tempban.use` |
| `/freeze <player>` | Freezes a player | `admintools.freeze.use` |
| `/unfreeze <player>` | Unfreezes a player | `admintools.unfreeze.use` |
| `/adtinfos` | Displays plugin information | `admintools.adtinfos.use` |

## Permissions

| Permission | Description | Default |
|---|---|---|
| `admintools.server.admin` | Administrator rank | OP |
| `admintools.server.dev` | Developer rank | OP |
| `admintools.server.supermoderator` | Super Moderator rank | OP |
| `admintools.server.moderator` | Moderator rank | OP |
| `admintools.server.guide` | Guide rank | OP |
| `admintools.tempban.use` | Use the temporary ban command | OP |
| `admintools.freeze.use` | Use the freeze command | OP |
| `admintools.unfreeze.use` | Use the unfreeze command | OP |
| `admintools.adtinfos.use` | Use the information command | Everyone |

Permissions can be managed using a compatible permissions plugin.

## Installation

1. Download or compile the AdminTools project.
2. Locate the generated `.jar` file.
3. Open your Minecraft server directory.
4. Place the `.jar` file inside the `plugins` folder.
5. Restart your server.
6. Configure staff permissions if necessary.

AdminTools will automatically register its commands and connection events when enabled.

## Project Structure

```text
AdminTools/
├── src/
│   ├── plugin.yml
│   ├── readme.md
│   └── fr/
│       └── harryruto/
│           └── admintools/
│               ├── Main.java
│               ├── commands/
│               │   ├── AdminToolsInfosCommand.java
│               │   ├── FreezePlayerCommand.java
│               │   ├── UnfreezePlayerCommand.java
│               │   └── TempBanCommand.java
│               └── events/
│                   ├── PlayerConnectionEvent.java
│                   └── PlayerUnconnectEvent.java
```

## Dependencies

- A Bukkit / Spigot-compatible Minecraft server.
- Java.
- A permissions plugin is recommended for managing staff ranks.

## Developer

**AdminTools** is developed by **Harryruto**.

The project is designed to provide practical moderation and administration tools for Minecraft servers.

---

*AdminTools is an evolving project. Additional features and improvements may be introduced in future releases.*
