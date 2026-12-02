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
        title("1. CREATION DES PERSONNAGES");
        Lutin lutin = new Lutin("Pipo", Gender.M, "lutin", 120, 0, false, 50);
        Elf elf = new Elf("Elvina", Gender.F, "elfe postier", 200, 0, false, 40);
        ChildVisitor child = new ChildVisitor("Lea", Gender.F, "enfant", 8, 0, false, 20);
        MischieviousLutin prankster = new MischieviousLutin("Farceur", Gender.M, "lutin farceur", 90, 0, false, 30);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.M, "renne", 6, 0, false, 60);
        Reindeer reindeer2 = new Reindeer("Comet", Gender.F, "renne", 5, 0, false, 55);
        Snowman snowman = new Snowman("Olaf", Gender.M, "bonhomme de neige", 2, 0, false, 35);
        Werewolf wolf = new Werewolf("Fenrir", Gender.M, "lycanthrope", 7, 0, false, 45,
                Werewolf.AgeCat.ADULT, 10, 0, Werewolf.Rank.BETA, 1, null);

        SimulatorCharacter[] all = {lutin, elf, child, prankster, reindeer, reindeer2, snowman, wolf};
        for (SimulatorCharacter c : all) {
            System.out.println("  " + c.getName() + " (" + c.getRace() + ", " + c.getGender()
                    + "), age " + c.getAge() + ", magie " + c.getMagic());
        }
        lutin.doNoise(lutin.getRace());
        check("Rudolph est une créature", reindeer instanceof Characters.Creatures.Creature);
        check("Pipo est un humanoïde", lutin instanceof Characters.Humanoids.Humanoid);

        title("2. CREATION DES BATIMENTS");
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

        title("3. REGLES D'ACCES (canAccept / welcomeCharacter)");
        check("Maison du Père Noël refuse le lutin", !house.welcomeCharacter(lutin));
        check("Tour de l'horloge refuse l'elfe", !tower.welcomeCharacter(elf));
        check("Chalet des hommes accepte Pipo (M)", maleCabin.welcomeCharacter(lutin));
        check("Chalet des hommes refuse Elvina (F)", !maleCabin.welcomeCharacter(elf));
        check("Chalet des femmes accepte Elvina (F)", femaleCabin.welcomeCharacter(elf));
        check("Chalet refuse un renne (créature)", !femaleCabin.welcomeCharacter(reindeer));
        check("Enclos accepte Rudolph", enclosure.welcomeCharacter(reindeer));
        check("Enclos accepte un 2e renne (même race)", enclosure.welcomeCharacter(reindeer2));
        check("Enclos refuse un bonhomme de neige (autre race)", !enclosure.welcomeCharacter(snowman));
        check("Enclos refuse un humanoïde", !enclosure.welcomeCharacter(child));
        check("Atelier accepte un humanoïde", workshop.welcomeCharacter(prankster));
        check("Atelier refuse une créature", !workshop.welcomeCharacter(wolf));
        check("Confiserie accepte tout le monde", confectionery.welcomeCharacter(wolf));
        check("Bureau de poste accepte l'enfant", office.welcomeCharacter(child));
        check("Réserve refuse les personnages", !stock.welcomeCharacter(lutin));

        System.out.println("\n  Etat après les placements :");
        for (SimulatorBuilding b : buildings) {
            System.out.print("  " + b.getClass().getSimpleName() + " -> ");
            System.out.print(b.showActualCharactersInBuildingAndBuildingInfo());
        }

        title("4. CAPACITE MAXIMALE");
        Enclosure small = new Enclosure(10, 1, Cleanliness.BON, true);
        check("Enclos d'1 place accepte le 1er renne", small.welcomeCharacter(reindeer));
        check("Enclos d'1 place est plein pour le 2e", !small.welcomeCharacter(reindeer2));

        title("5. LE PERE NOEL : DEPLACEMENTS (exceptions)");
        SantaClaus santa = new SantaClaus();
        try {
            santa.moveCharacter(lutin, maleCabin, workshop);
            check("Pipo déplacé du chalet vers l'atelier", workshop.contains(lutin) && !maleCabin.contains(lutin));
        } catch (InvalidActionException e) {
            check("Déplacement valide : exception inattendue " + e.getMessage(), false);
        }
        expectError(santa, lutin, workshop, workshop, "même bâtiment");
        expectError(santa, lutin, null, workshop, "bâtiment de départ null");
        expectError(santa, elf, workshop, office, "personnage absent du bâtiment de départ");
        expectError(santa, lutin, workshop, house, "destination qui refuse (maison du Père Noël)");

        title("6. ENTRETIEN DES BATIMENTS");
        check("Enclos sale et occupé : entretien impossible", !enclosure.canBeCleanUp());
        santa.askCleanService(enclosure);
        check("Enclos toujours MAUVAIS", enclosure.getCleanliness() == Cleanliness.MAUVAIS);
        Enclosure dirtyEmpty = new Enclosure(20, 2, Cleanliness.MAUVAIS, true);
        santa.askCleanService(dirtyEmpty);
        check("Enclos sale et vide : devient BON", dirtyEmpty.getCleanliness() == Cleanliness.BON);

        title("7. NOURRITURE ET RESERVE");
        stock.addFood(new Food(FoodType.BISCUIT));
        stock.addFood(new Food(FoodType.GRUAU_AVOINE));
        stock.showFood();
        check("La réserve contient 2 aliments", stock.getStock().size() == 2);
        check("Le 1er aliment s'appelle bien \"biscuit\"",
                stock.getStock().get(0).getName().equals("biscuit"));
        check("Le 1er aliment vaut 10", stock.getStock().get(0).getValue() == 10);
        confectionery.getPresentCharacters()[0].setHungerMeter(5);
        confectionery.feedEveryone();
        SimulatorCharacter sleeper = new Elf("Dormeur", Gender.M, "elfe postier", 100, 3, true, 10);
        check("Un personnage fatigué ne mange pas", !sleeper.eat(new Food(FoodType.BISCUIT)));

        title("8. ACTIVITES ET MAGIE");
        int magicBefore = workshop.getPresentCharacters()[0].getMagic();
        workshop.work();
        check("Le travail à l'atelier augmente la magie",
                workshop.getPresentCharacters()[0].getMagic() > magicBefore);
        child.play();
        System.out.println();
        check("L'enfant gagne +30 de magie en jouant (double d'un lutin)", child.getMagic() == 50);
        lutin.play();
        System.out.println();
        lutin.work();
        System.out.println();
        prankster.doPrank();
        reindeer.funeralEncounter(confectionery);
        System.out.println("  Magie totale du village : " + tower.countMagicLevel(buildings));
        tower.updateTime(135);
        System.out.println("  Heure à la tour de l'horloge : " + tower.getTime());
        check("8h00 + 2h15 = 10:15", tower.getTime().equals("10:15"));

        title("9. LYCANTHROPES");
        testWerewolves();

        title("10. VILLAGE");
        SantaClaussVillage village = new SantaClaussVillage(santa, 1000, 50, buildings);
        village.showEveryone();
        village.showEveryoneInAllBuildings();

        title("RESULTAT DES TESTS");
        System.out.println("  " + nbOk + " OK, " + nbFail + " ECHEC(S)");

        title("11. JEU (menu du Père Noël)");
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

    /** Vérifie qu'un déplacement invalide lève bien une InvalidActionException. */
    private static void expectError(SantaClaus santa, SimulatorCharacter c,
                                    SimulatorBuilding from, SimulatorBuilding to, String label) {
        try {
            santa.moveCharacter(c, from, to);
            check("Exception attendue : " + label, false);
        } catch (InvalidActionException e) {
            check("Exception levée : " + label + " -> \"" + e.getMessage() + "\"", true);
        }
    }

    /** Partie lycanthropes : meute, domination, reproduction, clan. */
    private static void testWerewolves() {
        Werewolf alphaMale = new Werewolf("Alpha-M", Gender.M, "lycanthrope", 5, 0, false, 10,
                Werewolf.AgeCat.ADULT, 15, 3, Werewolf.Rank.ALPHA, 2, null);
        Werewolf alphaFemale = new Werewolf("Alpha-F", Gender.F, "lycanthrope", 5, 0, false, 10,
                Werewolf.AgeCat.ADULT, 12, 3, Werewolf.Rank.ALPHA, 2, null);
        Werewolf beta = new Werewolf("Beta", Gender.M, "lycanthrope", 3, 0, false, 5,
                Werewolf.AgeCat.ADULT, 8, 0, Werewolf.Rank.BETA, 1, null);
        Werewolf gamma = new Werewolf("Gamma", Gender.M, "lycanthrope", 3, 0, false, 5,
                Werewolf.AgeCat.ADULT, 10, 0, Werewolf.Rank.GAMMA, 2, null);

        ArrayList<Werewolf> members = new ArrayList<>();
        members.add(beta);
        members.add(gamma);
        AlphaCouple couple = new AlphaCouple(alphaMale, alphaFemale);
        Pack pack = new Pack(couple, members);
        for (Werewolf w : new Werewolf[]{alphaMale, alphaFemale, beta, gamma}) {
            w.setPack(pack);
        }
        System.out.println("  " + pack);
        check("Le couple alpha est bien formé",
                pack.getCouple().getMale() == alphaMale && pack.getCouple().getFemale() == alphaFemale);

        System.out.println("\n  Tentative de domination de Gamma (force 10, impétuosité 2) sur Beta :");
        int levelBefore = gamma.getLevel();
        boolean dominated = gamma.domination(beta);
        System.out.println("  Résultat : " + dominated + " | rang de Gamma : " + gamma.getRank()
                + " | niveau : " + levelBefore + " -> " + gamma.getLevel());
        check("Gamma domine Beta", dominated);
        check("Gamma et Beta ont échangé leur rang",
                gamma.getRank() == Werewolf.Rank.BETA && beta.getRank() == Werewolf.Rank.GAMMA);

        System.out.println("\n  Tentative de domination sur la femelle alpha :");
        check("Impossible de dominer la femelle alpha", !beta.domination(alphaFemale));

        System.out.println("\n  Reproduction du couple alpha :");
        int sizeBefore = pack.getMembers().size();
        pack.reproduce(alphaMale, alphaFemale);
        check("Des louveteaux ont été ajoutés à la meute", pack.getMembers().size() > sizeBefore);

        System.out.println("\n  Clan :");
        ArrayList<Pack> packs = new ArrayList<>();
        packs.add(pack);
        Clan clan = new Clan("Clan de la Pleine Lune", packs);
        System.out.println(clan);
        int ageBefore = beta.getAge();
        clan.ageWerewolves();
        check("Les lycanthropes vieillissent d'un an", beta.getAge() == ageBefore + 1);
        clan.loveSeason();
        clan.evolvePacks();
        System.out.println(clan);

        Werewolf.Rank r = gamma.getRank();
        gamma.hurler(null);
        beta.entendreHurler(null);
        check("Le rang de Gamma reste défini", r != null);
    }
}