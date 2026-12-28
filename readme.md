# AdminTools

**Plugin Minecraft d'administration**

AdminTools est un plugin Minecraft développé en Java par **Harryruto**. Il a pour objectif de faciliter la gestion d'un serveur Minecraft grâce à différents outils destinés à l'équipe de modération et d'administration.

---

## Informations générales

| Information | Valeur |
|---|---|
| Nom | AdminTools |
| Version | 1.0 |
| Développeur | Harryruto |
| Langage | Java |
| API | Bukkit / Spigot |
| Licence | Non renseignée |

---

## Dépendance obligatoire : gestion des permissions

**AdminTools nécessite un plugin externe de gestion des permissions pour fonctionner correctement avec son système de grades.**

AdminTools ne possède pas son propre système de gestion des groupes et des permissions.

Un plugin externe est donc indispensable pour :

- Créer et gérer les groupes de permissions.
- Attribuer des grades aux joueurs.
- Définir les permissions associées à chaque grade.
- Gérer les accès des différents membres du serveur.

AdminTools récupère les permissions fournies par ce plugin externe afin d'identifier les grades des joueurs et d'appliquer les préfixes correspondants.

**Important :** la création des groupes, l'attribution des grades et la configuration des permissions doivent être effectuées directement depuis le plugin externe de gestion des permissions.

---

## Fonctionnalités

### Gestion des grades

AdminTools permet d'identifier différents grades sur le serveur grâce à un système de permissions externe.

Les grades disponibles sont :

- **Administrateur** : accès au grade administrateur.
- **Développeur** : identification des développeurs.
- **Super-Modérateur** : identification des super-modérateurs.
- **Modérateur** : identification des modérateurs.
- **Guide** : identification des guides.

Chaque grade dispose d'un préfixe personnalisé dans la liste des joueurs et d'un ordre d'affichage spécifique.

### Messages de connexion

Lorsqu'un joueur rejoint le serveur, plusieurs actions sont effectuées automatiquement :

- Attribution de son préfixe en fonction de ses permissions.
- Personnalisation de son nom dans la liste des joueurs.
- Attribution d'un ordre d'affichage.
- Envoi d'un message de bienvenue personnalisé.
- Personnalisation du message de connexion visible par les autres joueurs.

### Messages de déconnexion

Lorsqu'un joueur quitte le serveur, AdminTools affiche un message personnalisé indiquant son départ.

### Bannissement temporaire

Le plugin intègre une commande permettant de bannir temporairement un joueur.

La commande prévoit :

- Le choix du joueur concerné.
- Une durée de bannissement en millisecondes.
- Une raison de bannissement.
- Un message personnalisé lors de l'expulsion du joueur.
- L'affichage de la date de fin du bannissement.
- Un message de journalisation destiné à l'administration.

---

## Commandes

| Commande | Description | Permission |
|---|---|---|
| `/tempban` | Bannissement temporaire d'un joueur | `admintools.tempban.use` |

### Utilisation de TempBan

Syntaxe prévue :

```text
/tempban <joueur> <durée_en_ms> <raison>
```

Exemple :

```text
/tempban Steve 60000 Triche
```

La durée est exprimée en millisecondes :

| Durée | Valeur |
|---|---:|
| 1 seconde | 1 000 |
| 1 minute | 60 000 |
| 10 minutes | 600 000 |
| 1 heure | 3 600 000 |
| 1 jour | 86 400 000 |

---

## Permissions

Les permissions suivantes sont utilisées par AdminTools :

| Permission | Description | Par défaut |
|---|---|---|
| `admintools.tempban.use` | Utiliser la commande TempBan | OP |
| `admintools.server.dev` | Grade Développeur | OP |
| `admintools.server.admin` | Grade Administrateur | OP |
| `admintools.server.supermoderator` | Grade Super-Modérateur | OP |
| `admintools.server.moderator` | Grade Modérateur | OP |
| `admintools.server.guide` | Grade Guide | OP |

> [!NOTE]
>  Ces permissions doivent être configurées dans le plugin externe de gestion des permissions.
> Sans cela, seul le grade Admin et la commande tempban seront accesibles et seulement pour les joueurs **OP**

---

## Installation

1. Télécharger le fichier `.jar` d'AdminTools.
2. Télécharger et installer un plugin de gestion des permissions.
3. Ouvrir le dossier de son serveur Minecraft.
4. Accéder au dossier `plugins`.
5. Déposer les fichiers `.jar` des deux plugins dans ce dossier.
6. Redémarrer le serveur.
7. Configurer les groupes et les permissions depuis le plugin de gestion des permissions.

AdminTools sera chargé automatiquement au démarrage du serveur.

**Attention :** sans plugin de gestion des permissions correctement configuré, le système de grades d'AdminTools ne pourra pas fonctionner comme prévu.

---

## Structure du projet

```text
AdminTools/
├── src/
│   ├── plugin.yml
│   └── fr/
│       └── harryruto/
│           └── admintools/
│               ├── Main.java
│               ├── commands/
│               │   └── TempBanCommand.java
│               └── events/
│                   ├── PlayerConnectionEvent.java
│                   └── PlayerUnconnectEvent.java
```

---

## Journalisation

AdminTools affiche des messages dans la console lors de son activation et de sa désactivation.

Préfixes utilisés :

- `[AdminTools -- DEBUG]` : informations de fonctionnement.
- `[AdminTools -- LOGS]` : informations relatives aux bannissements.

---

## Développeur

**Harryruto**

Projet : AdminTools

Version actuelle : **1.0**

---

*AdminTools est un projet en développement. De nouvelles fonctionnalités pourront être ajoutées au fil des mises à jour.*
