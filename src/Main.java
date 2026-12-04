import Building.BellTower;
import Building.Cleanliness;
import Building.Confectionery;
import Building.Enclosure;
import Building.Cabins.FemaleCabin;
import Building.Cabins.MaleCabin;
import Building.Offices;
import Building.SantaClausHouse;
import Building.SimulatorBuilding;
import Building.StockRooms;
import Building.Workshops;
import Characters.Creatures.Reindeer;
import Characters.Creatures.Snowman;
import Characters.Creatures.Werewolves.AlphaCouple;
import Characters.Creatures.Werewolves.Clan;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Humanoids.ChildVisitor;
import Characters.Humanoids.Elf;
import Characters.Humanoids.Lutin;
import Characters.Humanoids.MischieviousLutin;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;
import Food.Food;
import Food.FoodType;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Programme de démonstration et de test manuel du village du Père Noël.
 * Chaque partie affiche des résultats avec des println, et check() indique
 * si le comportement obtenu est celui attendu (OK / ECHEC).
 */
public class Main {

    /** Magie totale du village à atteindre pour gagner / en dessous de laquelle on perd. */
    private static final int WIN_MAGIC = 1000;
    private static final int LOSE_MAGIC = 0;

    private static int nbOk = 0;
    private static int nbFail = 0;

    /** Affiche OK ou ECHEC selon la condition. */
    private static void check(String label, boolean condition) {
        if (condition) {
            nbOk++;
            System.out.println("  [OK]    " + label);
        } else {
            nbFail++;
            System.out.println("  [ECHEC] " + label);
        }
    }

    private static void title(String text) {
        System.out.println("\n==================== " + text + " ====================");
    }

    public static void main(String[] args) {

        // ==== CREATION DES PERSONNAGES ====
        Lutin lutin = new Lutin("Pipo", Gender.M, "lutin", 120, 0, false, 50);
        Elf elf = new Elf("Elvina", Gender.F, "elfe postier", 200, 0, false, 40);
        ChildVisitor child = new ChildVisitor("Lea", Gender.F, "enfant", 8, 0, false, 20);
        MischieviousLutin prankster = new MischieviousLutin("Farceur", Gender.M, "lutin farceur", 90, 0, false, 30);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.M, "renne", 6, 0, false, 60);
        Reindeer reindeer2 = new Reindeer("Comet", Gender.F, "renne", 5, 0, false, 55);
        Snowman snowman = new Snowman("Olaf", Gender.M, "bonhomme de neige", 2, 0, false, 35, 0, true);
        Werewolf wolf = new Werewolf("Fenrir", Gender.M, "lycanthrope", 7, 0, false, 45,
                Werewolf.AgeCat.ADULT, 10, 0, Werewolf.Rank.BETA, 1, null);


        SimulatorCharacter[] all = {lutin, elf, child, prankster, reindeer, reindeer2, snowman, wolf};

        // ==== CREATION DES BATIMENTS ====
        SantaClausHouse house = new SantaClausHouse(80, 0, Cleanliness.BON);
        BellTower tower = new BellTower(30, Cleanliness.BON);
        MaleCabin maleCabin = new MaleCabin(40, 3, Cleanliness.CORRECT);
        FemaleCabin femaleCabin = new FemaleCabin(40, 3, Cleanliness.CORRECT);
        Enclosure enclosure = new Enclosure(60, 3, Cleanliness.MAUVAIS, false);
        Confectionery confectionery = new Confectionery(50, 5, Cleanliness.BON);
        Workshops workshop = new Workshops(100, 4, Cleanliness.CORRECT);
        Offices office = new Offices(35, 2, Cleanliness.BON);
        StockRooms stock = new StockRooms(25, 0, Cleanliness.BON);

        SimulatorBuilding[] buildings = {house, tower, maleCabin, femaleCabin, enclosure,
                confectionery, workshop, office, stock};
        for (SimulatorBuilding b : buildings) {
            System.out.print("  " + b.getClass().getSimpleName() + " -> ");
            System.out.print(b.showActualCharactersInBuildingAndBuildingInfo());
        }

        // ==== UN SEUL PERE NOEL ====
        SantaClaus santa = new SantaClaus();

        // ==== UN SEUL VILLAGE DU PERE NOEL ====
        SantaClaussVillage village = new SantaClaussVillage(santa, 1000, 50, buildings);

        title("JEU (menu du Père Noël)");
        System.out.println("Voulez-vous jouer un tour ? (o/n)");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext() && scanner.next().equalsIgnoreCase("o")) {
            int turn = 1;
            boolean playing = true;
            while (playing && turn <= 3) {
                System.out.println("\n*** TOUR " + turn + " ***");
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