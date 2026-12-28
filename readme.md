# AdminTools

**Plugin Minecraft d'administration et de modération**

AdminTools est un plugin Minecraft développé en Java par **Harryruto**. Il propose différents outils destinés aux administrateurs et aux équipes de modération afin de faciliter la gestion quotidienne d'un serveur Minecraft.

Le plugin intègre notamment un système de grades, des messages personnalisés, le bannissement temporaire et un système de freeze avec protection contre les déconnexions.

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

AdminTools utilise le système de permissions Bukkit/Spigot pour identifier les grades et contrôler l'accès aux commandes.

Pour gérer facilement les groupes et attribuer les permissions aux joueurs, l'installation d'un plugin externe de gestion des permissions est recommandée.

Ce plugin permet notamment de :

- Créer et gérer les groupes.
- Attribuer des grades aux joueurs.
- Configurer les permissions de chaque groupe.
- Gérer les accès des membres du staff.

**Important :** AdminTools ne possède pas son propre système de gestion des groupes. La configuration des grades doit être effectuée depuis le plugin externe de permissions.

---

## Fonctionnalités

### 1. Gestion des grades

AdminTools reconnaît cinq grades :

| Grade | Permission | Ordre |
|---|---|---:|
| Guide | `admintools.server.guide` | 1 |
| Modérateur | `admintools.server.moderator` | 2 |
| Super-Modérateur | `admintools.server.supermoderator` | 3 |
| Administrateur | `admintools.server.admin` | 4 |
| Développeur | `admintools.server.dev` | 5 |

Chaque grade possède :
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

Lorsqu'un joueur quitte le serveur, un message personnalisé est affiché aux autres joueurs.

Le message reprend notamment le nom du joueur et indique son départ.

### 4. Bannissement temporaire (TempBan)

AdminTools intègre une commande de bannissement temporaire.

Fonctionnalités :
- Choix du joueur à bannir.
- Définition d'une durée en millisecondes.
- Ajout d'une raison.
- Expulsion du joueur.
- Affichage de la date de fin du bannissement.
- Enregistrement d'un message de journalisation dans la console.
- Notification de l'administration.

### 5. Immobilisation des joueurs (Freeze)

La commande `/freeze` permet aux membres autorisés du staff d'immobiliser un joueur.

Lorsqu'un joueur est freeze :
- Sa vitesse de marche est réglée sur `0`.
- Sa vitesse de vol est réglée sur `0`.
- Un message lui indique qu'il a été immobilisé par un modérateur.
- Il est averti qu'une déconnexion pendant le freeze entraînera un bannissement.

### 6. Libération des joueurs (Unfreeze)

La commande `/unfreeze` permet de libérer un joueur précédemment immobilisé.

Elle rétablit les vitesses par défaut de Minecraft :

| Propriété | Valeur |
|---|---:|
| Vitesse de marche | `0.2` |
| Vitesse de vol | `0.1` |

Le joueur peut ainsi se déplacer et voler à nouveau normalement.

### 7. Protection contre la déconnexion pendant un Freeze

AdminTools intègre un mécanisme de protection contre les joueurs qui quittent le serveur pendant leur immobilisation.

Si un joueur se déconnecte alors que sa vitesse de marche est égale à `0`, le plugin lui applique automatiquement un bannissement de **7 jours**.

| Information | Valeur |
|---|---|
| Déclencheur | Déconnexion pendant un Freeze |
| Durée du bannissement | 7 jours |
| Durée en millisecondes | `604800000` |
| Raison | Déconnexion lors d'un freeze |

Cette fonctionnalité vise à empêcher les joueurs de contourner une vérification de modération en quittant le serveur.

---

## Commandes

| Commande | Description | Permission |
|---|---|---|
| `/tempban` | Bannir temporairement un joueur | `admintools.tempban.use` |
| `/freeze` | Immobiliser un joueur | `admintools.freeze.use` |
| `/unfreeze` | Libérer un joueur | `admintools.unfreeze.use` |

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

Le joueur est immédiatement immobilisé.

### Unfreeze

**Syntaxe :**

```text
/unfreeze <joueur>
```

**Exemple :**

```text
/unfreeze Steve
```

Le joueur retrouve les vitesses de déplacement par défaut.

---

## Permissions

| Permission | Description | Par défaut |
|---|---|---|
| `admintools.tempban.use` | Utiliser TempBan | OP |
| `admintools.freeze.use` | Utiliser Freeze | OP |
| `admintools.unfreeze.use` | Utiliser Unfreeze | OP |
| `admintools.server.dev` | Grade Développeur | OP |
| `admintools.server.admin` | Grade Administrateur | OP |
| `admintools.server.supermoderator` | Grade Super-Modérateur | OP |
| `admintools.server.moderator` | Grade Modérateur | OP |
| `admintools.server.guide` | Grade Guide | OP |

Les permissions permettent de contrôler l'accès aux fonctionnalités et d'identifier les différents grades.

> **Note :** la configuration des groupes et l'attribution des permissions aux joueurs doivent être effectuées avec un plugin externe de gestion des permissions.

---

## Installation

1. Télécharger le fichier `AdminTools.jar`.
2. Installer un plugin externe de gestion des permissions si nécessaire.
3. Ouvrir le dossier du serveur Minecraft.
4. Accéder au dossier `plugins`.
5. Déposer le fichier `AdminTools.jar` dans ce dossier.
6. Redémarrer le serveur.
7. Configurer les permissions et les grades.

AdminTools sera automatiquement chargé au démarrage du serveur.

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
│               │   └── UnfreezePlayerCommand.java
│               └── events/
│                   ├── PlayerConnectionEvent.java
│                   └── PlayerUnconnectEvent.java
```

---

## Journalisation

AdminTools utilise différents préfixes pour identifier les messages dans la console :

- `[AdminTools -- DEBUG]` : informations relatives au fonctionnement du plugin.
- `[AdminTools -- LOGS]` : informations relatives aux bannissements.

Le plugin affiche également des messages lors de son activation et de sa désactivation.

---

## Développeur

**Harryruto**

Projet : AdminTools

Version actuelle : **1.0**

---

*AdminTools est un projet en développement. De nouvelles fonctionnalités et améliorations pourront être ajoutées au fil des mises à jour.*
