# Village de Noël

Projet Java réalisé dans le cadre du module R3.04 « Qualité de développement ». Il simule le village du Père Noël : des personnages vivent dans différents bâtiments, accomplissent des activités et contribuent à la magie du village. Le joueur incarne le Père Noël et intervient à chaque tour pour examiner les bâtiments, les faire nettoyer ou déplacer leurs occupants.

## Sommaire

- [Prérequis et lancement](#prérequis-et-lancement)
- [Règles du jeu](#règles-du-jeu)
- [Manuel d'utilisation](#manuel-dutilisation)
- [Scénarios pas à pas](#scénarios-pas-à-pas)
- [Tests](#tests)

## Prérequis et lancement

- JDK 17 ou version ultérieure ;
- Apache Maven.

Depuis la racine du dépôt, compiler le projet et exécuter les tests :

```bash
mvn clean test
```

Pour lancer la simulation en ligne de commande :

```bash
mvn package
java -cp target/classes Main
```

À la question « Voulez-vous jouer un tour ? (o/n) », répondre `o` pour commencer, puis choisir une difficulté (1 à 3). Toute autre réponse à la première question termine le programme.

## Règles du jeu

Au démarrage d'une partie, le joueur choisit une difficulté. Elle détermine le nombre d'actions disponibles par tour et le seuil de magie à atteindre pour gagner :

| Difficulté | Actions par tour | Magie pour gagner |
|---|---:|---:|
| Facile | 4 | 2 000 |
| Normale | 3 | 2 500 |
| Difficile | 2 | 3 000 |

La partie peut durer au maximum 50 tours. À chaque tour, le programme fait évoluer le village, affiche les événements, puis propose au joueur ses actions avec le menu du Père Noël. Le choix `0` permet de terminer les actions et de passer au tour suivant ; il n'est pas obligatoire d'utiliser toutes les actions.

Le niveau de magie affiché est la somme de la magie des personnages actuellement présents dans les bâtiments. Les personnages qui n'occupent aucun bâtiment ne sont donc pas comptabilisés.

- **Victoire :** atteindre le seuil de magie de la difficulté choisie.
- **Défaite :** tomber à 0 point de magie ou moins.
- **Fin de partie :** atteindre la limite de 50 tours sans avoir atteint l'un de ces seuils.

Les évolutions ne sont pas entièrement déterministes : les rencontres, déplacements, baisses de propreté, activités et événements des créatures comportent des choix aléatoires. Le résultat d'un scénario peut donc varier d'une partie à l'autre.

### Déroulement d'un tour

Avant le menu du joueur, le programme fait notamment vieillir et évoluer les loups-garous, vérifie si des bonshommes de neige fondent, fait évoluer la faim et la propreté, déclenche éventuellement des rencontres et des farces, puis produit parfois des bruits. Les déplacements automatiques ont lieu un tour sur deux. La tour de l'horloge avance ensuite de 60 minutes et les personnages présents à l'atelier travaillent. Le Père Noël dispose alors de trois actions.

La magie n'évolue pas de la même façon partout : l'atelier ajoute 10 points aux personnages présents à la fin de chaque tour ; certaines activités dans les bâtiments peuvent aussi en faire gagner ou modifier leur niveau. À l'inverse, les attaques de loups-garous et les bâtiments très mal entretenus peuvent faire perdre de la magie.

### Responsabilités principales

| Élément | Rôle |
|---|---|
| `Main` | Crée les personnages, les bâtiments et la colonie initiale, puis orchestre les tours et les conditions de fin. |
| `SantaClaus` | Propose les actions du joueur, examine les bâtiments, demande leur entretien et déplace un personnage. |
| `SantaClaussVillage` | Gère les personnages, les bâtiments, les déplacements automatiques, la faim, les farces et les événements de la colonie. |
| `SimulatorBuilding` | Regroupe les capacités, les occupants, la propreté et les règles communes d'accueil et de nettoyage. |
| `SimulatorCharacter` | Regroupe les caractéristiques et comportements communs : magie, faim, fatigue, activités et déplacements. |
| `BellTower` | Gère l'heure et calcule la magie totale des personnages présents dans les bâtiments. |
| `Food` et `FoodType` | Représentent les aliments et leur catégorie. |

Les bâtiments spécialisés définissent leurs propres règles d'accueil. Par exemple, l'atelier et le bureau accueillent des humanoïdes, l'enclos accueille des créatures d'une même race, et la confiserie accepte tous les personnages. Les capacités `Worker` et `Entertainable` décrivent des comportements réutilisables indépendamment de la classe concrète.

## Manuel d'utilisation

### Menu du Père Noël

Chaque tour affiche un menu semblable à celui-ci :

```text
--- Menu du Père Noël (3 action(s) restante(s)) ---
1. Consulter les informations du village
2. Demander l'entretien d'un bâtiment
3. Déplacer un personnage
0. Terminer le tour
```

Saisir le numéro de l'action, puis les numéros demandés par le programme. Les entrées attendues sont numériques, sauf la réponse initiale (`o` pour démarrer). Une action invalide affiche une erreur ; elle ne consomme pas d'action et le menu est de nouveau proposé.

#### Consulter les informations du village

1. Saisir `1` dans le menu du Père Noël.
2. Choisir `1` pour examiner un bâtiment, `2` pour consulter la fiche d'un personnage ou `3` pour afficher les informations de la colonie de loups-garous.
3. Pour examiner un bâtiment ou un personnage, sélectionner son numéro dans la liste. La fiche du personnage affiche ses caractéristiques et son bâtiment actuel ; les loups-garous affichent aussi leurs informations de rang.
4. Choisir `0` dans le sous-menu pour revenir au menu du Père Noël sans consommer d'action.

#### Demander l'entretien d'un bâtiment

1. Saisir `2` dans le menu du Père Noël.
2. Saisir le numéro du bâtiment.
3. Le nettoyage est réalisé seulement si le bâtiment est **MAUVAIS** et vide. Il retrouve alors l'état **BON**.
4. Si le bâtiment est occupé ou n'a pas besoin d'entretien, le programme explique pourquoi. Cette demande compte tout de même comme une action.

#### Déplacer un personnage

1. Saisir `3`.
2. Saisir le numéro du bâtiment de départ.
3. Dans la liste affichée, saisir l'index du personnage à déplacer (le premier a l'index `0`).
4. Saisir le numéro du bâtiment de destination.
5. Le déplacement n'est possible que si le personnage est bien dans le bâtiment de départ, que la destination a de la place et qu'elle accepte ce type de personnage.

En fin de tour, le programme affiche l'heure et la magie totale. Les déplacements automatiques peuvent ensuite modifier la répartition des occupants : il est donc utile de réexaminer un bâtiment avant de choisir un personnage.

### Numéros des bâtiments

Les numéros ci-dessous correspondent à la liste affichée dans la partie initialisée par `Main`. Ils servent aux exemples des scénarios ; il est conseillé de vérifier la liste du programme si l'initialisation est modifiée.

| Numéro | Bâtiment | Capacité initiale | Occupation initiale |
|---:|---|---:|---|
| 0 | Maison du Père Noël | 0 | Vide |
| 1 | Tour de l'horloge | 0 | Vide |
| 2 | Cabane des hommes | 5 | Lutins, elfe et visiteur selon les événements |
| 3 | Cabane des femmes | 5 | Lutins, elfes et visiteuse selon les événements |
| 4 | Enclos | 3 | Deux rennes |
| 5 | Confiserie | 5 | Vide |
| 6 | Atelier | 4 | Deux fées |
| 7 | Bureau | 2 | Vide |
| 8 | Réserve | 0 | Vide |
| 9 | École | 6 | Vide |
| 10 | Terrain de jeu | 8 | Vide |

Les bonshommes de neige sont créés au démarrage, mais ne sont pas placés dans un bâtiment par l'initialisation actuelle. Comme le calcul de magie porte sur les occupants des bâtiments, ils ne contribuent pas au total tant qu'ils n'en occupent pas un.

## Scénarios pas à pas

Les exemples ci-dessous supposent l'ordre des bâtiments du tableau précédent. Les événements aléatoires peuvent modifier les occupants ou le niveau de magie ; adaptez les index de personnages aux listes effectivement affichées.

### Scénario 1 : observer l'atelier puis terminer le tour

1. Depuis la racine du projet, lancer `mvn package`.
2. Lancer `java -cp target/classes Main`.
3. À la question de démarrage, saisir `o`.
4. Laisser s'exécuter les événements du premier tour et attendre le menu du Père Noël.
5. Saisir `1` pour ouvrir les informations du village, puis `1` pour examiner un bâtiment.
6. Saisir `6` pour sélectionner l'atelier.
7. Vérifier ses informations et ses occupants ; l'inspection consomme une action.
8. Au menu suivant, saisir `0` pour terminer le tour.
9. Lire l'heure et la magie totale affichées, puis observer le début du tour suivant.

### Scénario 2 : déplacer un personnage de la cabane vers l'atelier

L'atelier accepte les humanoïdes. À l'état initial, les cabanes contiennent des lutins, des elfes et des visiteurs, qui peuvent donc être accueillis dans l'atelier s'il reste de la place.

1. Démarrer une partie en répondant `o`, puis attendre le menu du Père Noël.
2. Saisir `3` pour déplacer un personnage.
3. Saisir `2` pour choisir la cabane des hommes comme bâtiment de départ.
4. Lire les noms proposés et saisir l'index d'un occupant humanoïde encore présent (par exemple, l'index affiché à côté de `Pipo` ou de `Marx`).
5. Saisir `6` pour choisir l'atelier comme destination.
6. Vérifier le message de déplacement. Si le bâtiment est plein ou si l'accueil échoue, le programme affiche une erreur et permet de refaire un choix.
7. Saisir `1`, puis `1`, puis `6` pour examiner l'atelier et vérifier sa nouvelle occupation.
8. Saisir `0` pour terminer le tour. À la fin des tours suivants, les personnages restés dans l'atelier peuvent contribuer au gain de magie associé au travail.

Le déplacement automatique, qui se produit un tour sur deux, peut ensuite faire changer les personnages de bâtiment. Le résultat dépend également des autres événements de la simulation.

### Scénario 3 : nettoyer la réserve lorsqu'elle est sale

La réserve ne peut pas accueillir de personnage et est donc vide dans le scénario initial. Son état commence à **BON** ; il faut attendre que les événements aléatoires le fassent éventuellement passer à **MAUVAIS** avant de pouvoir la nettoyer.

1. Démarrer une partie en répondant `o`.
2. Au menu, saisir `1`, puis `1`, puis `8` pour examiner la réserve.
3. Si elle est **BON** ou **CORRECT**, saisir `0` pour terminer le tour.
4. Répéter l'inspection entre les tours jusqu'à ce que son état soit **MAUVAIS**. La baisse de propreté est aléatoire : cela peut prendre plusieurs tours.
5. Au menu, saisir `2` pour demander un entretien.
6. Saisir `8` pour sélectionner la réserve.
7. Vérifier le message confirmant le nettoyage et le retour à l'état **BON**.
8. Saisir `0` pour terminer les actions restantes et continuer la partie.

### Scénario 4 : suivre l'évolution de la partie jusqu'à sa fin

1. Démarrer une partie en répondant `o`.
2. À chaque menu, examiner le niveau de magie et choisir des actions utiles au village : inspecter les bâtiments, déplacer des humanoïdes vers des bâtiments d'activité s'ils ont de la place, ou nettoyer un bâtiment **MAUVAIS** et vide.
3. Saisir `0` lorsque vous souhaitez passer aux événements et au tour suivants.
4. Suivre l'heure et la magie totale affichées à la fin de chaque tour. Les événements aléatoires peuvent augmenter ou réduire la magie et modifier la population.
5. La partie s'arrête dès que la magie atteint 2 000 (victoire) ou tombe à 0 (défaite). Si aucun seuil n'est atteint après 50 tours, la partie se termine à la limite prévue.

## Tests

Les tests automatisés sont écrits avec JUnit 5 et se trouvent dans `src/test/java`. Ils couvrent notamment les bâtiments, les déplacements et activités des personnages, la faim et la confiserie, le sommeil, les loups-garous, les rencontres et la réserve.

Pour exécuter l'ensemble des tests :

```bash
mvn test
```
