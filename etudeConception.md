# R3.04 : Qualité de développement
# Étude de conception - Village du Père Noël

## 1. Membres de l'équipe

- FRANCOIS Ewan
- MATIC CHARBI Nina

## 2. Objectif du projet

Le projet est une simulation en Java du village du Père Noël. Le programme crée des personnages, des créatures, des bâtiments et une colonie de loups-garous, puis fait évoluer cette simulation à chaque tour.

Le joueur représente le Père Noël. Il peut consulter les occupants du village, demander l'entretien d'un bâtiment et déplacer un personnage vers un autre bâtiment compatible.

Une partie possède trois difficultés :

| Difficulté | Actions par tour | Magie nécessaire |
|---|---:|---:|
| Facile | 4 | 2 000 |
| Normale | 3 | 3 000 |
| Difficile | 2 | 5 000 |

La partie est limitée à 10 tours dans `Main`. Elle est remportée lorsque la magie totale atteint le seuil choisi. Elle est perdue lorsque la magie totale devient inférieure ou égale à 0.

## 3. Architecture générale

Le projet suit une architecture organisée par paquets fonctionnels :

```text
src/main/java/
├── Abilities/
│   ├── Entertainable.java
│   └── Worker.java
├── Building/
│   ├── Cabins/
│   │   ├── Cabin.java
│   │   ├── FemaleCabin.java
│   │   └── MaleCabin.java
│   ├── BellTower.java
│   ├── Cleanliness.java
│   ├── Confectionery.java
│   ├── Enclosure.java
│   ├── InvalidCleanException.java
│   ├── InvalidRemoveCharacterException.java
│   ├── InvalidWelcomeCharacterException.java
│   ├── Office.java
│   ├── Playground.java
│   ├── SantaClausHouse.java
│   ├── School.java
│   ├── Shop.java
│   ├── SimulatorBuilding.java
│   ├── StockRoom.java
│   └── Workshop.java
├── Characters/
│   ├── Creatures/
│   │   ├── Werewolves/
│   │   │   ├── AgeCat.java
│   │   │   ├── AlphaCouple.java
│   │   │   ├── Colony.java
│   │   │   ├── Howl.java
│   │   │   ├── Pack.java
│   │   │   ├── Rank.java
│   │   │   └── Werewolf.java
│   │   ├── Creature.java
│   │   ├── NorthSpirit.java
│   │   ├── Reindeer.java
│   │   └── Snowman.java
│   ├── Humanoids/
│   │   ├── ChildVisitor.java
│   │   ├── Elf.java
│   │   ├── Fairy.java
│   │   ├── Humanoid.java
│   │   ├── Lutin.java
│   │   └── Prank.java
│   └── SimulatorCharacter.java
├── Food/
│   ├── Food.java
│   └── FoodType.java
├── Utils/
│   ├── Generate.java
│   └── TurnMessages.java
├── Difficulty.java
├── InvalidActionException.java
├── Main.java
├── SantaClaus.java
└── SantaClaussVillage.java

src/test/java/
├── BuildingTest.java
├── CharacterBuildingActivityTest.java
├── EnclosureTest.java
├── FuneralEncounterTest.java
├── HungerAndConfectioneryTest.java
├── SantaClausTest.java
├── SleepSystemTest.java
├── SnowManTest.java
├── StockRoomTest.java
└── WerewolfTest.java
```

## 4. Organisation des paquets

### 4.1. Paquet `Characters`

`SimulatorCharacter` contient les données communes à tous les personnages : nom, genre, âge, race, jauges de faim et de fatigue, niveau de magie et bâtiment actuel. Il fournit également les comportements communs de nourriture, de sommeil, d'activité et de déplacement.

Les sous-hiérarchies sont :

- `Creature` pour les créatures ;
- `Humanoid` pour les humanoïdes ;
- `Werewolves` pour les loups-garous, leurs meutes et leur colonie.

### 4.2. Paquet `Building`

`SimulatorBuilding` contient les caractéristiques communes à tous les bâtiments : surface, capacité maximale, capacité courante, propreté et liste des occupants. Chaque sous-classe définit les personnages qu'elle accepte grâce à `canAccept`.

Les classes spécialisées représentent les activités ou fonctions du village : atelier, bureau, cabanes, confiserie, école, terrain de jeu, magasin, réserve, enclos, tour de l'horloge et maison du Père Noël.

### 4.3. Paquets `Abilities` et `Food`

`Worker` et `Entertainable` définissent des capacités indépendantes de l'héritage principal. Elles permettent notamment aux lutins, elfes, fées et créatures d'assurer des rôles spécifiques.

`Food` décrit un aliment et `FoodType` liste ses catégories sous forme d'énumération.

### 4.4. Paquets `Utils` et classes centrales

`Generate` centralise la génération aléatoire. `TurnMessages` rassemble les messages du tour par catégorie avant leur affichage.

`SantaClaussVillage` orchestre les personnages et les bâtiments. `SantaClaus` représente l'utilisateur via un patron Singleton. `Main` initialise les données de départ et enchaîne les tours.

## 5. Modélisation orientée objet

### 5.1. Héritage

`SimulatorCharacter` et `SimulatorBuilding` sont les deux classes abstraites centrales. Elles regroupent les attributs et comportements communs afin d'éviter leur duplication.

Les classes concrètes spécialisent ces comportements :

- `Humanoid`, `Creature` et leurs sous-classes spécialisent les personnages ;
- `Workshop`, `Office`, `Enclosure`, `Confectionery`, `Cabin`, etc. spécialisent les bâtiments.

La hiérarchie `Cabin` utilise une classe scellée :

```java
public sealed class Cabin extends SimulatorBuilding
        permits FemaleCabin, MaleCabin {}
```

`FemaleCabin` et `MaleCabin` sont les seules sous-classes autorisées. Elles permettent de séparer les règles d'accueil selon le genre.

### 5.2. Interfaces et capacités

`Worker` décrit les capacités de travail. `Entertainable` décrit les personnages capables d'être divertis ou de participer à des activités. Le code utilise ces interfaces pour exprimer des capacités sans imposer une unique relation d'héritage.

### 5.3. Énumérations

Les états et types fermés sont représentés par des énumérations :

- `Gender` : genre d'un personnage ;
- `Cleanliness` : BON, CORRECT ou MAUVAIS ;
- `FoodType` : catégories d'aliments ;
- `Difficulty` : facile, normale ou difficile ;
- `Rank`, `AgeCat` et `Prank` : états propres aux loups-garous et aux lutins ;
- `HowlType` : type de hurlement.

### 5.4. Exceptions

Les règles invalides utilisent des exceptions dédiées :

- `InvalidActionException` pour une commande ou un déplacement invalide ;
- `InvalidWelcomeCharacterException` pour un personnage refusé par un bâtiment ;
- `InvalidCleanException` pour un entretien impossible ;
- `InvalidRemoveCharacterException` lors du retrait d'un personnage absent ou d'un bâtiment vide.

### 5.5. Patrons de conception

- **Singleton** : `SantaClaus` garantit une seule instance du Père Noël ;
- **Holder** : `SantaClausHolder` réalise l'initialisation paresseuse de cette instance ;
- **Stratégie implicite** : `canAccept` adapte les règles d'accueil à chaque bâtiment ;
- **Composition** : une colonie contient des meutes, une meute contient un couple alpha et des membres.

## 6. Gestion des données

### 6.1. Collections utilisées

- `ArrayList` conserve les personnages, les bâtiments, les occupants et les membres de meute ;
- `Map<FoodType, Integer>` et `EnumMap` représentent les quantités disponibles dans la réserve ;
- `Iterator` parcourt et retire des entrées de stock lors des opérations de consommation ;
- `EnumMap` classe les messages de chaque tour par catégorie.

### 6.2. Accès aux occupants

Chaque bâtiment conserve sa liste d'occupants et son compteur `currentCapacity`. Une arrivée appelle `welcomeCharacter`, qui vérifie la capacité et la compatibilité du personnage. Un départ appelle `removeCharacter`, qui retire aussi la référence au bâtiment depuis le personnage.

Le déplacement manuel du Père Noël vérifie l'existence des bâtiments, la présence du personnage dans le bâtiment de départ, la différence entre les bâtiments et la compatibilité de la destination.

## 7. Règles principales de la simulation

### 7.1. Évolution d'un tour

À chaque tour, `Main` appelle les services suivants :

1. vieillissement des loups-garous ;
2. gestion de la saison de reproduction ;
3. évolution de la hiérarchie des meutes ;
4. création éventuelle de nouvelles meutes ;
5. génération de hurlements ;
6. transformations possibles ;
7. fonte possible des bonshommes de neige ;
8. baisse de faim ;
9. rencontres funèbres ;
10. baisse de propreté ;
11. mise à jour des farces ;
12. bruit aléatoire des personnages ;
13. déplacement automatique éventuel ;
14. avance de l'horloge ;
15. travail des personnages de l'atelier ;
16. vérification de la magie totale et menu du joueur.

Les déplacements automatiques sont réalisés lorsque le numéro du tour est pair.

### 7.2. Bâtiments

Les règles d'accueil sont les suivantes :

| Bâtiment | Règle principale |
|---|---|
| Cabane des hommes | humanoïdes masculins |
| Cabane des femmes | humanoïdes féminins |
| Atelier | tous les humanoïdes |
| Bureau | accueil selon les règles définies dans `Office` |
| École | accueil selon les règles définies dans `School` |
| Terrain de jeu | accueil selon les règles définies dans `Playground` |
| Magasin | accueil selon les règles définies dans `Shop` |
| Confiserie | tous les personnages |
| Enclos | créatures de la même race |
| Maison du Père Noël | aucun personnage accepté |
| Tour de l'horloge | aucun personnage accepté |
| Réserve | aucun personnage accepté |

Un bâtiment mauvais perd définitivement 50 points de magie à ses occupants lors du passage de l'état `CORRECT` à `MAUVAIS`.

### 7.3. Personnages

Les personnages possèdent une jauge de faim et une jauge de fatigue. Lorsqu'un personnage est épuisé, il peut être déplacé vers sa cabane selon son genre. Lorsqu'il est affamé, il peut rejoindre la confiserie.

Les activités peuvent faire gagner ou perdre de la magie selon l'état du personnage. À la fin de chaque tour, les humanoïdes présents dans l'atelier gagnent 10 points de magie supplémentaires.

### 7.4. Colonie de loups-garous

La colonie utilise des couples alpha, des meutes et des loups solitaires. Elle gère :

- la reproduction tous les quatre tours ;
- l'évolution des rangs et des facteurs de domination ;
- la création de meutes à partir de solitaires compatibles ;
- les hurlements agressifs, soumis, dominants et de meute ;
- les transformations ;
- les rencontres avec les humanoïdes.

Lors d'une rencontre, un humanoïde choisi dans le bâtiment peut être retiré du village et les témoins peuvent perdre 30 points de magie chacun.

## 8. Algorithmes et complexité

### Parcours des collections

La majorité des mises à jour parcourt des `ArrayList` avec des boucles ou des itérations Java. Pour `n` personnages ou bâtiments, un parcours simple est généralement en `O(n)`. Les opérations imbriquées, comme la recherche d'une destination compatible pour chaque personnage, peuvent atteindre `O(n × m)` où `m` est le nombre de bâtiments.

### Recherche d'une place

Pour accueillir un personnage, le programme vérifie d'abord la capacité du bâtiment puis appelle `canAccept`. Ces deux opérations permettent de refuser immédiatement un déplacement sans parcourir inutilement tous les occupants.

### Gestion de la réserve

La réserve utilise un `EnumMap<FoodType, Integer>`. Une consommation parcourt l'entrée correspondante avec un `Iterator` pour décrémenter ou supprimer l'aliment épuisé. L'accès par `FoodType` évite les recherches textuelles et fournit une structure adaptée à un nombre limité de catégories.

### Génération probabiliste

`Generate.tryChance` augmente progressivement la difficulté des essais successifs, tandis que `Generate.rd` fournit un entier aléatoire borné. Ces fonctions servent aux rencontres, aux événements de propreté, aux reproductions, aux hurlements et aux transformations.

### Mélange du type de personnage

Les choix aléatoires utilisent les listes de personnages ou de bâtiments plutôt qu'une implantation de tri. L'instruction mentionnant un tri dans une version précédente n'est donc pas exacte : le projet actuel ne contient pas d'algorithme de tri explicite.

## 9. Interaction utilisateur

Le programme propose d'abord de démarrer une partie. Il demande ensuite la difficulté, puis affiche à chaque tour :

- les événements de la simulation ;
- l'heure ;
- la magie totale ;
- le menu du Père Noël.

Les actions disponibles sont :

1. consulter les informations d'un bâtiment, d'un personnage ou de la colonie ;
2. demander l'entretien d'un bâtiment ;
3. déplacer un personnage.

Une entrée invalide affiche un message et ne consomme pas l'action. L'action `0` termine le tour sans obliger le joueur à utiliser toutes ses actions.

## 10. Choix techniques

- Java 17 ;
- Maven pour la compilation, les tests et la génération de la documentation ;
- JUnit 5 pour les tests unitaires ;
- Java standard uniquement, sans framework externe ;
- interface en ligne de commande ;
- Unicode UTF-8 dans les sources ;
- allocations de collections dynamiques adaptées aux populations variables ;
- types énumérés pour éviter les chaînes libres dans les états importants.
