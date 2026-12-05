# R3.04 : Qualité de développement, Village du Père Noël

### Membre de l'équipe 

- FRANCOIS Ewan
- MATIC CHARBI Nina

### Objectif de l'application

L'application a pour objectif la création d'une simulation réaliste du village du père Noël.

## Architecture global du projet

```text
├── src/
│   ├── Abilities/                  # Interfaces de capacités partagées
│   │   ├── Entertainable.java
│   │   └── Worker.java
│   ├── Building/                   # Bâtiments et logique associée
│   │   ├── Cabins/
│   │   │   ├── Cabin.java
│   │   │   ├── FemaleCabin.java
│   │   │   └── MaleCabin.java
│   │   ├── BellTower.java
│   │   ├── Cleanliness.java        # Énumération d'état de propreté
│   │   ├── Confectionery.java
│   │   ├── Enclosure.java
│   │   ├── InvalidWelcomeCharacterException.java
│   │   ├── Offices.java
│   │   ├── Playground.java
│   │   ├── SantaClausHouse.java
│   │   ├── Schools.java
│   │   ├── Shops.java
│   │   ├── SimulatorBuilding.java  # Classe abstraite de base des bâtiments
│   │   ├── StockRooms.java
│   │   └── Workshops.java
│   ├── Characters/                 # Personnages et créatures de la simulation
│   │   ├── Creatures/
│   │   │   ├── Werewolves/
│   │   │   │   ├── AlphaCouple.java
│   │   │   │   ├── Clan.java
│   │   │   │   ├── Howl.java
│   │   │   │   ├── Pack.java
│   │   │   │   └── Werewolf.java
│   │   │   ├── Creature.java
│   │   │   ├── NorthSpirit.java
│   │   │   ├── Reindeer.java
│   │   │   └── Snowman.java
│   │   ├── Humanoids/
│   │   │   ├── ChildVisitor.java
│   │   │   ├── Elf.java
│   │   │   ├── Humanoid.java
│   │   │   ├── Lutin.java
│   │   │   └── MischievousLutin.java
│   │   └── SimulatorCharacter.java
│   ├── Food/                       # Gestion de la nourriture
│   │   ├── Food.java
│   │   └── FoodType.java
│   ├── InvalidActionException.java
│   ├── Main.java                   # Point d'entrée de l'application
│   ├── SantaClaus.java
│   ├── SantaClaussVillage.java     # Coeur / simulation du village
│   └── VillageFrame.java           # Interface graphique (fenêtre)
└── test/                         # Tests unitaires
    ├── EnclosureTest.java
    ├── SantaClausTest.java
    └── SnowManTest.java

```

## Organisation des paquetages

La logique qu'on a décider de prendre pour la réalisation des paquetages est de séparer le projet en plusieurs grande sous-partie.

Ici, on a :

**Food** --> Contient toute les classes en lien à la nourriture

**Character** --> Contient toute les classes en lien aux personnages avec leurs méthodes et caractéristiques

**Character/Creature** --> Contient toutes les créatures

**Character/Creature/Werewolf** --> Contient tous les lycanthropes

**Character/Humanoid** --> Contient tous les humanoïd

**Building** --> Contient toute les classe en lien avec les bâtiments

**Building/Cabin** --> Les deux cabin *Male* et *Female* pour séparer le genre

**Abilities** --> Contient les deux interfaces *Entertainable* et *Worker*

## Modélisation orientée objet et concepts Java

Pour structurer la simulation du village du Père Noël de manière modulaire et évolutive, 
la conception s'appuie sur les mécanismes de la programmation orientée objet en Java :

* **Classes abstraites et héritage :** Les classes de base (telles que `SimulatorBuilding` et `SimulatorCharacter`, complétées par `Creature`, `Humanoid` et `Cabin`) 
regroupent les propriétés et comportements communs afin d'éviter la duplication de code. Les classes concrètes (`Workshops`, `StockRooms`, `Reindeer`, `Snowman`, `Lutin`, `MischievousLutin`, `FemaleCabin`, `MaleCabin`, etc.) 
spécialisent ensuite ces comportements selon leur rôle dans le village.

* **Interfaces (`Abilities`) :** Les interfaces `Worker` et `Entertainable` définissent des contrats de capacités indépendantes de la hiérarchie principale d'héritage, permettant d'attribuer ces rôles à différentes entités de la simulation.

* **Types énumérés (`Cleanliness`, `FoodType`) :** Les énumérations garantissent un ensemble fermé et typé de valeurs pour l'état de propreté ou les types de nourriture, limitant les erreurs liées aux saisies libres.

* **Types scellés et généricité :** L'utilisation de types scellés permet de contrôler strictement les sous-types autorisés sur certaines hiérarchies, 
tandis que la généricité sécurise le typage des collections et composants réutilisables.

* **Gestion des exceptions :** Les exceptions dédiées (`InvalidActionException`, `InvalidWelcomeCharacterException`) signalent explicitement les violations de règles de simulation (actions impossibles ou accueil invalide) plutôt que d'échouer silencieusement.

## Structure des données et algorithmes

### Structures de données et collections
Pour gérer les entités du village et leurs interactions au fil des tours de jeu, plusieurs collections Java ont été retenues selon les besoins d'accès
indiqués dans le sujet :

* **`ArrayList` :** Utilisée pour stocker les collections dynamiques nécessitant un parcours fréquent et un accès indexé, notamment la liste des bâtiments du village (`SantaClaussVillage`), les occupants des bâtiments (`SimulatorBuilding`, `Enclosure`, `Cabin`) et les membres des meutes (`Pack`).

* **Parcours via `Iterator` :** Les itérateurs sont utilisés lors des phases de mise à jour de la simulation afin de parcourir les collections et de retirer dynamiquement des éléments (personnages sortants, ressources consommées) sans risque d'erreur de modification concurrente.

### Algorithme de tri et optimisation
* **Algorithme retenu :** *(bubble sort)* appliqué sur une liste de bâtiment définit dans le *main*.
* **Justification et complexité :** Ce choix permet d'obtenir une complexité en $O(n \log n)$, garantissant de bonnes performances même lorsque le nombre d'entités dans la simulation augmente.