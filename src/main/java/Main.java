import Building.BellTower;
import Building.Cleanliness;
import Building.Confectionery;
import Building.Enclosure;
import Building.Cabins.FemaleCabin;
import Building.Cabins.MaleCabin;
import Building.Office;
import Building.Playground;
import Building.SantaClausHouse;
import Building.School;
import Building.SimulatorBuilding;
import Building.StockRoom;
import Building.Workshop;

import Characters.Creatures.Reindeer;
import Characters.Creatures.Snowman;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Creatures.Werewolves.AlphaCouple;
import Characters.Creatures.Werewolves.AgeCat;
import Characters.Creatures.Werewolves.Rank;
import Characters.Humanoids.ChildVisitor;
import Characters.Humanoids.Elf;
import Characters.Humanoids.Fairy;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;
import Utils.TurnMessages;


import static Utils.Generate.tryChance;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;


public class Main {

    private static final int LOSE_MAGIC = 0;
    private static final int MAX_TURNS = 10;

    private static void title(String text) {
        System.out.println("\n==================== " + text + " ====================");
    }

    /**
     * Gestion d'une tournée dans le village.
     * @param village Le village dans lequel on joue.
     * @param turn Le numéro de la tournée.
     */
    private static void perTurn(SantaClaussVillage village, int turn) {
        // == GESTION DES COLONIES DE LOUPS-GAROUS ====
        village.getColony().ageWerewolves();
        village.getColony().loveSeason(turn);
        village.getColony().evolvePacks();
        village.getColony().checkForNewPack();
        village.getColony().generateHowls();
        village.getColony().transformWerewolves();

        // == GESTION DES PERSONNAGES ==
        village.checkForMeltingSnowmen();
        village.updateCharacterHungerMeter(turn);
        int i = 0;
        while (tryChance(50,25, i)) {
            village.funeralEncounter();
            i++;
        }
        village.buildingCleanlinessDecrease();
        village.updatePranks();
        village.makeCharacterDoNoise();
    }

    private static void placeCharacter(SimulatorBuilding building, SimulatorCharacter character) {
        if (!building.welcomeCharacter(character)) {
            String nom = building.getClass().getSimpleName();
            System.out.println(" /!\\ " + character.getName() + " N'a pas pus rentrer dans " + nom);
        }
    }

    private static Difficulty chooseDifficulty(Scanner scanner) {
        while (true) {
            System.out.println("\nChoisissez une difficulté :");
            System.out.println("1. Facile (4 actions par tour, victoire à 2000 points de magie)");
            System.out.println("2. Normale (3 actions par tour, victoire à 3000 points de magie)");
            System.out.println("3. Difficile (2 actions par tour, victoire à 5000 points de magie)");
            System.out.print("Votre choix : ");

            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        return Difficulty.EASY;
                    case 2:
                        return Difficulty.NORMAL;
                    case 3:
                        return Difficulty.HARD;
                    default:
                        System.out.println("Choix invalide : entrez 1, 2 ou 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Choix invalide : entrez un nombre.");
                scanner.nextLine();
            }
        }
    }

    public static void main(String[] args) throws InvalidActionException {

        // ==== CREATION DES PERSONNAGES (placé dans une liste pour mieux gérer l'aléatoire) ====
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 40, 74, 10, 0);
        Lutin lutin2 = new Lutin("Lou", Gender.F, 88, 55, 60, 10, 0);
        Lutin lutin3 = new Lutin("Alice", Gender.F, 59, 16, 45, 10, 0);
        Elf elf = new Elf("Elvina", Gender.F, 200, 80, 80, 20);
        Elf elf2 = new Elf("Ylis", Gender.F, 144, 70, 70, 20);
        Elf elf3 = new Elf("Marx", Gender.M, 187, 85, 85, 20);
        Fairy fairy = new Fairy("Luna", Gender.F, 150, 60, 60, 25);
        Fairy fairy2 = new Fairy("Stella", Gender.F, 140, 55, 55, 25);
        ChildVisitor child = new ChildVisitor("Lea", Gender.F, 8, 24, 55, 40);
        ChildVisitor child2 = new ChildVisitor("Leo", Gender.M, 7, 19, 40, 40);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.M, 6, 100, 65, 60);
        Reindeer reindeer2 = new Reindeer("Comet", Gender.F, 5, 100, 67, 55);
        Snowman snowman = new Snowman("Olaf", Gender.M, 2, 70, 89, 35, 0, true);
        Snowman snowman1 = new Snowman("Lope", Gender.M, 1, 55, 100, 35, 0, true);

        ArrayList<SimulatorCharacter> characters = new ArrayList<SimulatorCharacter>(List.of(
            lutin, lutin2, lutin3, elf, elf2, elf3, fairy, fairy2, child, child2, reindeer, reindeer2, snowman, snowman1
        ));

        // === CREATION D'UNE COLONIE DE LOUPS-GAROUS ====
        Colony colony = new Colony("Colonie de la forêt", new ArrayList<>(List.of(
                new Pack(new AlphaCouple(
                    new Werewolf("Alpha Male", Gender.M, 5, 95, 50, 50, AgeCat.ADULT, 10, 0, Rank.ALPHA, 1, null),
                    new Werewolf("Alpha Female", Gender.F, 4, 80,30, 45, AgeCat.ADULT, 9, 0, Rank.ALPHA, 1, null)),
                new ArrayList<>(List.of(
                    new Werewolf("Beta Male", Gender.M, 3, 8, 60, 40, AgeCat.ADULT, 8, 0, Rank.BETA, 1, null),
                    new Werewolf("Omega Female", Gender.F, 2, 25, 10, 35, AgeCat.YOUNG, 7, 0, Rank.OMEGA, 1, null)))
        ))));

        // ==== CREATION DES BATIMENTS ====
        SantaClausHouse house = new SantaClausHouse(80, 0, Cleanliness.BON);
        BellTower tower = new BellTower(30, Cleanliness.BON);
        MaleCabin maleCabin = new MaleCabin(40, 5, Cleanliness.CORRECT);
        FemaleCabin femaleCabin = new FemaleCabin(40, 5, Cleanliness.CORRECT);
        Enclosure enclosure = new Enclosure(60, 30, Cleanliness.MAUVAIS, false);
        Enclosure enclosure2 = new Enclosure(60, 30, Cleanliness.MAUVAIS, false);
        Confectionery confectionery = new Confectionery(50, 5, Cleanliness.BON);
        Workshop workshop = new Workshop(100, 4, Cleanliness.CORRECT);
        Office office = new Office(35, 5, Cleanliness.BON);
        StockRoom stock = new StockRoom(25, 0, Cleanliness.BON);
        School school = new School(60, 12, Cleanliness.CORRECT);
        Playground playground = new Playground(80, 15, Cleanliness.CORRECT);

        ArrayList<SimulatorBuilding> buildings = new ArrayList<>(List.of(
            house, tower, maleCabin, femaleCabin, enclosure, enclosure2, confectionery, workshop, office, stock,
            school, playground
        ));


        // === PLACE LES PERSONNAGES DANS DES BATIMENTS DE DEPART ===
        placeCharacter(maleCabin, lutin);
        placeCharacter(maleCabin, elf3);
        placeCharacter(maleCabin, child2);

        placeCharacter(femaleCabin, lutin2);
        placeCharacter(femaleCabin, lutin3);
        placeCharacter(femaleCabin, elf);
        placeCharacter(femaleCabin, elf2);
        placeCharacter(femaleCabin, child);

        placeCharacter(workshop, fairy);
        placeCharacter(workshop, fairy2);

        placeCharacter(enclosure, reindeer);
        placeCharacter(enclosure, reindeer2);

        // ==== UN SEUL PERE NOEL ====
        SantaClaus santa = SantaClaus.getInstance();

        // ==== UN SEUL VILLAGE DU PERE NOEL ====
        SantaClaussVillage village = new SantaClaussVillage(santa, characters, 1000, 50, buildings, colony);

        title("JEU (menu du Père Noël)");
        System.out.println("Voulez-vous jouer un tour ? (o/n)");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext() && scanner.next().equalsIgnoreCase("o")) {
            Difficulty difficulty = chooseDifficulty(scanner);
            System.out.println("Difficulté choisie : " + difficulty.getLabel() + ".");
            int turn = 1;
            boolean playing = true;
            while (playing && turn <= MAX_TURNS) {
                System.out.println("\n*** TOUR " + turn + " ***");
                TurnMessages.beginTurn();
                perTurn(village, turn);
                village.moveCharacterInDifferentBuilding(turn);
                tower.updateTime(60);
                workshop.work();
                TurnMessages.displayTurn();
                int magic = tower.countMagicLevel(buildings);
                System.out.println("Heure : " + tower.getTime() + " | magie totale : " + magic);
                if (magic >= difficulty.getVictoryMagic()) {
                    System.out.println("VICTOIRE ! La tournée du Père Noël peut partir.");
                    playing = false;
                } else if (magic <= LOSE_MAGIC) {
                    System.out.println("DEFAITE : la magie de Noël est trop faible.");
                    playing = false;
                } else {
                    santa.play(buildings, scanner, difficulty.getActionsPerTurn(), characters, colony);
                    turn++;
                }
            }
            if (turn > MAX_TURNS) {
                System.out.println("DEFAITE : le Père Noël n'a pas pu terminer sa tournée à temps.");
            }
            System.out.println("Fin de la partie.");
        }
    }
}