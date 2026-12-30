# AdminTools

**A lightweight Minecraft server administration and moderation plugin developed by Harryruto.**

AdminTools is a Java-based plugin designed to simplify Minecraft server management. It provides staff rank identification, customized player messages, moderation commands and automated punishment systems.

The plugin focuses on providing useful administration features while keeping configuration and usage straightforward.

---

## General Information

| Information | Value |
|---|---|
| Name | AdminTools |
| Version | 1.3 |
| Developer | Harryruto |
| Language | Java |
| API | Bukkit / Spigot |
| Main class | `fr.harryruto.admintools.Main` |

## Features

### Staff Rank System

AdminTools automatically identifies staff members through their permissions and assigns them a corresponding rank.

Available ranks:

| Rank | Permission | Display order |
|---|---|---:|
| Administrator | `admintools.server.admin` | 5 |
| Developer | `admintools.server.dev` | 4 |
| Super Moderator | `admintools.server.supermoderator` | 3 |
| Moderator | `admintools.server.moderator` | 2 |
| Guide | `admintools.server.guide` | 1 |
| Player | No permission required | Default |

Each rank has a dedicated colored prefix.

Prefixes are displayed in:
- The player's display name.
- The server player list.
- The personalized welcome message.

The player list order is also automatically adjusted according to the player's rank.

### Player Connection System

When a player joins the server, AdminTools automatically:

- Detects their staff rank.
- Assigns their corresponding prefix.
- Updates their display name.
- Updates their player list name.
- Sets their player list position.
- Sends a personalized welcome message.
- Displays additional information to administrators.
- Announces the player's arrival to the server.

Administrators also receive a reminder about permission configuration and a link to the project documentation.

### Player Disconnection System

When a player leaves the server:

- A customized departure message is displayed.
- AdminTools checks whether the player is currently frozen.
- If the player disconnects while frozen, a seven-day ban is automatically applied.

This system helps moderators handle players who leave during an active moderation session.

### Moderation System

AdminTools includes several commands designed to help staff members manage players.

#### Temporary Ban

The `/tempban` command allows authorized staff members to temporarily ban players.

**Syntax:**

```text
/tempban <player> <duration> <reason>
```

**Examples:**

```text
/tempban Steve 30s Cheating
/tempban Steve 10m Cheating
/tempban Steve 2h Griefing
/tempban Steve 7d Exploiting
```

Supported duration formats:

| Unit | Description |
|---|---|
| `s` | Seconds |
| `m` | Minutes |
| `h` | Hours |
| `d` | Days |
| `w` | Weeks |
| `y` | Years (365 days) |

Numeric durations without a suffix are also interpreted as milliseconds.

**Examples:**

| Duration | Format |
|---|---|
| 30 seconds | `30s` |
| 1 minute | `1m` |
| 10 minutes | `10m` |
| 1 hour | `1h` |
| 1 day | `1d` |
| 1 week | `1w` |
| 1 year | `1y` |

When a ban is issued, the plugin:

- Applies the temporary ban.
- Records the reason.
- Calculates the expiration date.
- Disconnects the affected player.
- Sends a customized ban message.
- Notifies the moderator.
- Announces the punishment to the server.

#### Freeze

The `/freeze` command prevents a player from moving by setting their walking and flying speeds to zero.

**Syntax:**

```text
/freeze <player>
```

The affected player receives a notification explaining that they have been frozen and that disconnecting will result in a ban.

#### Unfreeze

The `/unfreeze` command restores the player's default walking and flying speeds.

**Syntax:**

```text
/unfreeze <player>
```

Restored speeds:

- Walking speed: `0.2`
- Flying speed: `0.1`

### Plugin Information

The `/adtinfos` command displays information about AdminTools directly in the Minecraft chat.

**Syntax:**

```text
/adtinfos
```

Displayed information:

- Plugin name.
- Current version.
- Developer.

---

## Commands

| Command | Description | Permission |
|---|---|---|
| `/tempban <player> <duration> <reason>` | Temporarily bans a player | `admintools.tempban.use` |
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

Permissions can be managed using a compatible permissions management plugin.

---

## Installation

1. Download or compile the AdminTools project.
2. Locate the generated `.jar` file.
3. Open your Minecraft server directory.
4. Place the `.jar` file inside the `plugins` folder.
5. Restart your server.
6. Configure staff permissions using your permissions plugin.

Once enabled, AdminTools automatically registers its commands and event listeners.

## Project Structure

```text
AdminTools/
├── src/
│   ├── plugin.yml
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
└── README.md
```

## Dependencies

- A Minecraft server compatible with Bukkit or Spigot.
- Java.
- A permissions management plugin (recommended).

## Developer

**Harryruto**

AdminTools is an independently developed Minecraft administration project.

The project is continuously evolving, with the goal of providing additional moderation and server management tools in future releases.

---

*For updates and additional information, visit the official GitHub repository.*
