import Building.Cleanliness;
import Building.Confectionery;
import Building.Cabins.MaleCabin;
import Building.SimulatorBuilding;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;
import Characters.Creatures.Werewolves.Colony;
import Food.Food;
import Food.FoodType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la gestion de la faim (losingFoodEveryTwoTurn),
 * le déplacement automatique vers la Confectionery et la méthode eat().
 */
public class HungerAndConfectioneryTest {

    private MaleCabin maleCabin;
    private Confectionery confectionery;
    private Lutin lutin;
    private Colony colony;
    private SantaClaussVillage village;

    @BeforeEach
    void setUp() {
        maleCabin = new MaleCabin(40, 5, Cleanliness.CORRECT);
        confectionery = new Confectionery(50, 5, Cleanliness.BON);

        // Création d'un lutin avec 100 de faim au départ
        ArrayList<SimulatorCharacter> characters = new ArrayList<>();
        lutin = new Lutin("Pipo", Gender.M, 120, 100, false, 10, 0);
        characters.add(lutin);
        maleCabin.welcomeCharacter(lutin);

        colony = new Colony("Colonie de la forêt", new ArrayList<>());
        ArrayList<SimulatorBuilding> buildings = new ArrayList<>();
        buildings.add(maleCabin);
        buildings.add(confectionery);
        SantaClaus santa = SantaClaus.getInstance();
        village = new SantaClaussVillage(santa, characters, 500, 20, buildings, colony);
    }

    @Test
    void TestCharacterPerdPasNourritureSurTourImpair() {
        lutin.losingFoodEveryTwoTurn(1, confectionery);

        assertEquals(100, lutin.getHungerMeter(), "La faim ne doit pas baisser sur un tour impair.");
        assertEquals(maleCabin, lutin.getCurrentBuilding(), "Le personnage doit rester dans son bâtiment.");
    }

    @Test
    void testCharacterPerdDeLaNourritureChaqueDeuxTours() {
        lutin.losingFoodEveryTwoTurn(2, confectionery);

        assertEquals(92, lutin.getHungerMeter(), "La faim doit diminuer de 8 points sur un tour pair.");
        assertEquals(maleCabin, lutin.getCurrentBuilding(), "Le personnage ne doit pas encore aller à la Confectionery.");
    }

    @Test
    void testCharacterMovesToConfectioneryWhenStarving() {
        lutin.setHungerMeter(18);

        lutin.losingFoodEveryTwoTurn(2, confectionery);

        assertEquals(10, lutin.getHungerMeter(), "La faim doit être descendue à 10.");
        assertEquals(confectionery, lutin.getCurrentBuilding(), "Le personnage affamé doit se déplacer vers la Confectionery.");
        assertTrue(confectionery.contains(lutin), "La Confectionery doit contenir le personnage.");
        assertFalse(maleCabin.contains(lutin), "Le bâtiment d'origine ne doit plus contenir le personnage.");
    }

    @Test
    void testCharacterNeSeDeplacePasSiConfectioneryPleine() {
        Confectionery smallConfectionery = new Confectionery(20, 1, Cleanliness.BON);
        Lutin blocker = new Lutin("Lou", Gender.F, 88, 100, false, 10, 0);
        smallConfectionery.welcomeCharacter(blocker);

        lutin.setHungerMeter(15);
        lutin.losingFoodEveryTwoTurn(2, smallConfectionery);

        assertEquals(7, lutin.getHungerMeter());
        assertEquals(maleCabin, lutin.getCurrentBuilding(), "Si la Confectionery est pleine, le personnage reste où il est.");
    }

    @Test
    void testVillageUpdateCharacterHungerMeter() {
        lutin.setHungerMeter(16);

        village.updateCharacterHungerMeter(2);

        assertEquals(8, lutin.getHungerMeter());
        assertEquals(confectionery, lutin.getCurrentBuilding(), "Le village doit déclencher le déplacement vers la Confectionery.");
    }

    @Test
    void testEatRefuseHorsConfectionery() {
        lutin.setHungerMeter(50);

        boolean ate = lutin.eat(new Food(FoodType.BISCUIT));

        assertFalse(ate, "Le personnage ne doit pas pouvoir manger en dehors de la Confectionery.");
        assertEquals(50, lutin.getHungerMeter(), "La faim ne doit pas changer si le repas est refusé.");
    }

    @Test
    void testEatRefuseQuandEndormiDansConfectionery() {
        lutin.move(confectionery);
        lutin.setHungerMeter(40);
        lutin.setTirednessMeter(true);

        boolean ate = lutin.eat(new Food(FoodType.BISCUIT));

        assertFalse(ate, "Un personnage endormi ne doit pas pouvoir manger même dans la Confectionery.");
        assertEquals(40, lutin.getHungerMeter(), "La faim ne doit pas augmenter si le personnage dort.");
    }

    @Test
    void testEatRefuseSiFoodNull() {
        lutin.move(confectionery);
        lutin.setHungerMeter(40);

        boolean ate = lutin.eat(null);

        assertFalse(ate, "eat(null) doit renvoyer false.");
        assertEquals(40, lutin.getHungerMeter(), "La faim ne doit pas changer si la nourriture est null.");
    }

    @Test
    void testEatAugmenteFaimEtPlafonneA100() {
        lutin.move(confectionery);
        lutin.setHungerMeter(90);

        boolean ate = lutin.eat(new Food(FoodType.BISCUIT));

        assertTrue(ate, "Le personnage doit pouvoir manger dans la Confectionery.");
        assertEquals(100, lutin.getHungerMeter(), "La faim doit augmenter et être plafonnée à 100.");
    }

    @Test
    void testFeedLePersonnageApresQuilSoitPartis() {
        // 1. Le lutin devient affamé au tour 2 (18 - 8 = 10) et va à la Confectionery
        lutin.setHungerMeter(18);
        lutin.losingFoodEveryTwoTurn(2, confectionery);
        assertEquals(confectionery, lutin.getCurrentBuilding());

        // 2. Dans la Confectionery, il mange un BISCUIT (+10) : 10 + 10 = 20
        boolean ateInside = lutin.eat(new Food(FoodType.BISCUIT));
        assertTrue(ateInside, "Le lutin doit pouvoir manger une fois dans la Confectionery.");
        assertEquals(20, lutin.getHungerMeter(), "La jauge de faim doit remonter de 10 après un biscuit.");

        // 3. Une fois reparti de la Confectionery, il ne peut plus manger
        lutin.move(maleCabin);
        assertEquals(maleCabin, lutin.getCurrentBuilding());

        boolean ateOutside = lutin.eat(new Food(FoodType.BISCUIT));
        assertFalse(ateOutside, "Une fois sorti de la Confectionery, le lutin ne doit plus pouvoir manger.");
        assertEquals(20, lutin.getHungerMeter(), "La faim ne doit plus bouger hors de la Confectionery.");
    }
}