# AdminTools

**Minecraft Administration & Moderation Plugin**

AdminTools est un plugin Minecraft développé en Java par **Harryruto**. Il a pour objectif de simplifier la gestion d'un serveur Minecraft grâce à différents outils destinés aux équipes d'administration et de modération.

Le plugin propose notamment un système de grades, des messages personnalisés, le bannissement temporaire, l'immobilisation des joueurs et une commande permettant d'identifier le développeur.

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

## Dépendance : gestion des permissions

**AdminTools nécessite un plugin externe de gestion des permissions pour gérer correctement les grades des joueurs.**

Le plugin ne possède pas son propre système de gestion des groupes et des permissions.

Un plugin externe permet notamment de :

- Créer et gérer les groupes de permissions.
- Attribuer des grades aux joueurs.
- Définir les permissions associées à chaque grade.
- Gérer les accès des différents membres du staff.

AdminTools utilise les permissions Bukkit/Spigot pour identifier les grades et appliquer les préfixes correspondants.

**Important :** la création des groupes, l'attribution des grades et la configuration des permissions doivent être effectuées depuis le plugin externe de gestion des permissions.

Sans configuration particulière, les permissions déclarées avec `default: op` sont accessibles par défaut aux joueurs OP.

---

## Fonctionnalités

### 1. Gestion des grades

AdminTools reconnaît cinq grades différents grâce au système de permissions :

| Grade | Permission | Ordre d'affichage |
|---|---|---:|
| Guide | `admintools.server.guide` | 1 |
| Modérateur | `admintools.server.moderator` | 2 |
| Super-Modérateur | `admintools.server.supermoderator` | 3 |
| Administrateur | `admintools.server.admin` | 4 |
| Développeur | `admintools.server.dev` | 5 |

Chaque grade dispose de :

- Un préfixe personnalisé.
- Un ordre d'affichage dans la liste des joueurs.
- Une identification visuelle dans les messages de connexion.

### 2. Messages de connexion

Lorsqu'un joueur rejoint le serveur, AdminTools effectue automatiquement plusieurs actions :

- Identification de son grade.
- Attribution de son préfixe.
- Personnalisation de son nom dans la liste des joueurs.
- Définition de son ordre d'affichage.
- Envoi d'un message de bienvenue personnalisé.
- Personnalisation du message de connexion visible par les autres joueurs.

### 3. Messages de déconnexion

Lorsqu'un joueur quitte le serveur, AdminTools affiche un message personnalisé indiquant son départ.

Le message reprend notamment le nom du joueur.

### 4. Bannissement temporaire (TempBan)

AdminTools intègre une commande permettant de bannir temporairement un joueur.

Fonctionnalités :

- Choix du joueur concerné.
- Définition d'une durée en millisecondes.
- Ajout d'une raison de bannissement.
- Expulsion du joueur.
- Affichage de la date de fin du bannissement.
- Enregistrement d'un message de journalisation dans la console.
- Notification de l'administration.

### 5. Immobilisation des joueurs (Freeze)

La commande `/freeze` permet aux membres autorisés du staff d'immobiliser un joueur.

Lorsqu'un joueur est freeze :

- Sa vitesse de marche est réglée sur `0`.
- Sa vitesse de vol est réglée sur `0`.
- Un message lui indique qu'il a été immobilisé.
- Il est averti qu'une déconnexion pendant le freeze entraînera un bannissement.

Cette fonctionnalité est particulièrement utile lors des vérifications effectuées par l'équipe de modération.

### 6. Libération des joueurs (Unfreeze)

La commande `/unfreeze` permet de rétablir les vitesses de déplacement d'un joueur précédemment immobilisé.

Les valeurs suivantes sont appliquées :

| Propriété | Valeur |
|---|---:|
| Vitesse de marche | `0.2f` |
| Vitesse de vol | `0.1f` |

Le joueur peut ainsi se déplacer et voler à nouveau normalement.

### 7. Protection contre la déconnexion pendant un Freeze

AdminTools intègre un mécanisme destiné à empêcher les joueurs de contourner une vérification de modération en quittant le serveur.

Lorsqu'un joueur se déconnecte avec une vitesse de marche égale à `0`, le plugin lui applique automatiquement un bannissement de 7 jours.

| Information | Valeur |
|---|---|
| Déclencheur | Déconnexion avec une vitesse de marche égale à 0 |
| Durée du bannissement | 7 jours |
| Durée en millisecondes | `604800000` |
| Raison | Déconnexion lors d'un freeze |

### 8. Informations sur le développeur (Dev)

AdminTools intègre une commande permettant d'afficher les informations relatives au développeur du plugin.

La commande `/dev` affiche le message suivant :

```text
Ce plugin a été développé par Harryruto.
```

Elle permet aux joueurs de connaître facilement l'auteur du plugin.

---

## Commandes

| Commande | Description | Permission |
|---|---|---|
| `/tempban` | Bannir temporairement un joueur | `admintools.tempban.use` |
| `/freeze` | Immobiliser un joueur | `admintools.freeze.use` |
| `/unfreeze` | Libérer un joueur | `admintools.unfreeze.use` |
| `/dev` | Afficher le développeur du plugin | Aucune |

### TempBan

**Syntaxe :**

```text
/tempban <joueur> <durée_en_ms> <raison>
```

**Exemple :**

```text
/tempban Steve 60000 Triche
```

La durée est exprimée en millisecondes.

| Durée | Valeur |
|---|---:|
| 1 seconde | 1 000 |
| 1 minute | 60 000 |
| 10 minutes | 600 000 |
| 1 heure | 3 600 000 |
| 1 jour | 86 400 000 |
| 1 semaine | 604 800 000 |

### Freeze

**Syntaxe :**

```text
/freeze <joueur>
```

**Exemple :**

```text
/freeze Steve
```

Le joueur ciblé est immédiatement immobilisé.

### Unfreeze

**Syntaxe :**

```text
/unfreeze <joueur>
```

**Exemple :**

```text
/unfreeze Steve
```

Le joueur ciblé retrouve les vitesses de déplacement par défaut de Minecraft.

### Dev

**Syntaxe :**

```text
/dev
```

**Résultat :**

```text
Ce plugin a été développé par Harryruto.
```

---

## Permissions

Les permissions utilisées par AdminTools sont les suivantes :

| Permission | Description | Par défaut |
|---|---|---|
| `admintools.tempban.use` | Utiliser TempBan | OP |
| `admintools.freeze.use` | Utiliser Freeze | OP |
| `admintools.unfreeze.use` | Utiliser Unfreeze | OP |
| `admintools.server.admin` | Grade Administrateur | OP |
| `admintools.server.dev` | Grade Développeur | OP |
| `admintools.server.supermoderator` | Grade Super-Modérateur | OP |
| `admintools.server.moderator` | Grade Modérateur | OP |
| `admintools.server.guide` | Grade Guide | OP |

> **Note :** les permissions doivent être configurées depuis un plugin externe de gestion des permissions pour attribuer les grades aux joueurs.

La commande `/dev` ne nécessite aucune permission particulière dans son code actuel.

---

## Installation

1. Télécharger le fichier `AdminTools.jar`.
2. Installer un plugin externe de gestion des permissions si nécessaire.
3. Ouvrir le dossier du serveur Minecraft.
4. Accéder au dossier `plugins`.
5. Déposer le fichier `AdminTools.jar` dans ce dossier.
6. Redémarrer le serveur.
7. Configurer les groupes et les permissions depuis le plugin de gestion des permissions.

AdminTools sera automatiquement chargé au démarrage du serveur.

**Attention :** sans configuration des permissions, les grades personnalisés ne pourront pas être attribués normalement aux joueurs non OP.

---

## Structure du projet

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
│               │   ├── TempBanCommand.java
│               │   ├── FreezePlayerCommand.java
│               │   ├── UnfreezePlayerCommand.java
│               │   └── DevCommand.java
│               └── events/
│                   ├── PlayerConnectionEvent.java
│                   └── PlayerUnconnectEvent.java
```

---

## Journalisation

AdminTools utilise différents préfixes pour identifier les messages dans la console :

- `[AdminTools -- DEBUG]` : informations relatives au fonctionnement du plugin.
- `[AdminTools -- LOGS]` : informations relatives aux bannissements.

Le plugin affiche également des messages dans la console lors de son activation et de sa désactivation.

---

## Développeur

**Harryruto**

Projet : AdminTools

Version actuelle : **1.0**

---

*AdminTools est un projet en développement. De nouvelles fonctionnalités et améliorations pourront être ajoutées au fil des mises à jour.*
