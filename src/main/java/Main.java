import Building.BellTower;
import Building.Cleanliness;
import Building.Confectionery;
import Building.Enclosure;
import Building.Cabins.FemaleCabin;
import Building.Cabins.MaleCabin;
import Building.Office;
import Building.SantaClausHouse;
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
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;

import static Utils.Generate.tryChance;
import static Utils.Generate.choose;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * Programme de démonstration et de test manuel du village du Père Noël.
 * Chaque partie affiche des résultats avec des println, et check() indique
 * si le comportement obtenu est celui attendu (OK / ECHEC).
 */
public class Main {

    /** Magie totale du village à atteindre pour gagner / en dessous de laquelle on perd. */
    private static final int WIN_MAGIC = 1000;
    private static final int LOSE_MAGIC = 0;
    private static List<Snowman> snowmen = null;

    private static void title(String text) {
        System.out.println("\n==================== " + text + " ====================");
    }

    private static void perTurn(SantaClaussVillage village, int turn) {
        // Verifie si les bonhommes de neige fondent
        if (snowmen != null) {
            for (SimulatorBuilding building : village.getCurrentBuildings()) { 
                for (SimulatorCharacter c : building.getPresentCharacters()) {
                    if (c instanceof Snowman snowman) {
                        snowman.killSnowman(building);
                    }
                }
            }
        }

        // == GESTION DES COLONIES DE LOUPS-GAROUS ====
        village.getColony().ageWerewolves();
        village.getColony().loveSeason(turn);
        village.getColony().evolvePacks();
        village.getColony().ageWerewolves();

        // == GESTION DE LA PERTE DE NOURRITURE DES PERSONNAGES ==
        village.updateCharacterHungerMeter(turn);

        // == GESTION DE LA PROPRETE DES BATIMENTS ==
        int i = 0;
        while (tryChance(100,20,i)) {
            SimulatorBuilding building = choose(village.getCurrentBuildings());
            building.decreaseCleanliness();
            i++;
        }
    }

    private static void placeCharacter(SimulatorBuilding building, SimulatorCharacter character) {
        if (!building.welcomeCharacter(character)) {
            System.out.println(" /!\\ " + character.getName() + " N'a pas pus rentrer dans " + building.getClass().getName());
        }
    }

    public static void main(String[] args) throws InvalidActionException {

        // ==== CREATION DES PERSONNAGES (placé dans une liste pour mieux gérer l'aléatoire) ====
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, false, 10, 0);
        Lutin lutin2 = new Lutin("Lou", Gender.F, 88, 100, false, 10, 0);
        Lutin lutin3 = new Lutin("Alice", Gender.F, 59, 100, false, 10, 0);
        Elf elf = new Elf("Elvina", Gender.F, 200, 100, false, 20);
        Elf elf2 = new Elf("Ylis", Gender.F, 144, 100, false, 20);
        Elf elf3 = new Elf("Marx", Gender.M, 187, 100, false, 20);
        ChildVisitor child = new ChildVisitor("Lea", Gender.F, 8, 100, false, 40);
        ChildVisitor child2 = new ChildVisitor("Leo", Gender.M, 7, 100, false, 40);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.M, 6, 100, false, 60);
        Reindeer reindeer2 = new Reindeer("Comet", Gender.F, 5, 100, false, 55);
        Snowman snowman = new Snowman("Olaf", Gender.M, 2, 100, false, 35, 0, true);
        Snowman snowman1 = new Snowman("Lope", Gender.M, 1, 100, false, 35, 0, true);

        // === CREATION D'UNE COLONIE DE LOUPS-GAROUS ====
        Colony colony = new Colony("Colonie de la forêt", new ArrayList<>(List.of(
                new Pack(
                        new AlphaCouple(
                                new Werewolf("Alpha Male", Gender.M, 5, 0, false, 50,
                                        AgeCat.ADULT, 10, 0, Rank.ALPHA, 1, null),
                                new Werewolf("Alpha Female", Gender.F, 4, 0, false, 45,
                                        AgeCat.ADULT, 9, 0, Rank.ALPHA, 1, null)
                ),
                new ArrayList<>(List.of(
                        new Werewolf("Beta Male", Gender.M, 3, 0, false, 40,
                                AgeCat.ADULT, 8, 0, Rank.BETA, 1, null),
                        new Werewolf("Omega Female", Gender.F, 2, 0, false, 35,
                                AgeCat.YOUNG, 7, 0, Rank.OMEGA, 1, null)
                ))
        ))));

        // ==== CREATION DES BATIMENTS ====
        SantaClausHouse house = new SantaClausHouse(80, 0, Cleanliness.BON);
        BellTower tower = new BellTower(30, Cleanliness.BON);
        MaleCabin maleCabin = new MaleCabin(40, 5, Cleanliness.CORRECT);
        FemaleCabin femaleCabin = new FemaleCabin(40, 5, Cleanliness.CORRECT);
        Enclosure enclosure = new Enclosure(60, 3, Cleanliness.MAUVAIS, false);
        Confectionery confectionery = new Confectionery(50, 5, Cleanliness.BON);
        Workshop workshop = new Workshop(100, 4, Cleanliness.CORRECT);
        Office office = new Office(35, 2, Cleanliness.BON);
        StockRoom stock = new StockRoom(25, 0, Cleanliness.BON);

        // === PLACE LES PERSONNAGES DANS DES BATIMENTS DE DEPART ===
        placeCharacter(maleCabin, lutin);
        placeCharacter(maleCabin, elf3);
        placeCharacter(maleCabin, child2);

        placeCharacter(femaleCabin, lutin2);
        placeCharacter(femaleCabin, lutin3);
        placeCharacter(femaleCabin, elf);
        placeCharacter(femaleCabin, elf2);
        placeCharacter(femaleCabin, child);

        placeCharacter(enclosure, reindeer);
        placeCharacter(enclosure, reindeer2);

        ArrayList<SimulatorBuilding> buildings = new ArrayList<>();
        buildings.add(house);buildings.add(tower);buildings.add(maleCabin);
        buildings.add(femaleCabin);buildings.add(enclosure);buildings.add(confectionery);
        buildings.add(workshop);buildings.add(office);buildings.add(stock);
        for (SimulatorBuilding b : buildings) {
            System.out.print("  " + b.getClass().getSimpleName() + " -> ");
            System.out.print(b.showActualCharactersInBuildingAndBuildingInfo());
        }

        // ==== UN SEUL PERE NOEL ====
        SantaClaus santa = new SantaClaus();

        // ==== UN SEUL VILLAGE DU PERE NOEL ====
        SantaClaussVillage village = new SantaClaussVillage(santa, 1000, 50, buildings, colony);

        title("JEU (menu du Père Noël)");
        System.out.println("Voulez-vous jouer un tour ? (o/n)");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext() && scanner.next().equalsIgnoreCase("o")) {
            int turn = 1;
            boolean playing = true;
            while (playing && turn <= 50) {
                System.out.println("\n*** TOUR " + turn + " ***");
                perTurn(village, turn);
                village.moveCharacterInDifferentBuilding(turn);
                tower.updateTime(60);
                workshop.work();
                int magic = tower.countMagicLevel(buildings);
                System.out.println("Heure : " + tower.getTime() + " | magie totale : " + magic);
                if (magic >= WIN_MAGIC) {
                    System.out.println("VICTOIRE ! La tournée du Père Noël peut partir.");
                    playing = false;
                } else if (magic <= LOSE_MAGIC) {
                    System.out.println("DEFAITE : la magie de Noël est trop faible.");
                    playing = false;
                } else {
                    santa.play(buildings, scanner);
                    turn++;
                }
            }
            System.out.println("Fin de la partie.");
        }
    }
}