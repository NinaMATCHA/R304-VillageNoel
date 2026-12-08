import Building.Cleanliness;
import Building.Confectionery;
import Building.Cabins.MaleCabin;
import Building.SimulatorBuilding;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import Characters.Creatures.Werewolves.Colony;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la gestion de la faim (losingFoodEveryTwoTurn)
 * et le déplacement automatique vers la Confectionery.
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
        lutin = new Lutin("Pipo", Gender.M, 120, 100, false, 10, 0);
        maleCabin.welcomeCharacter(lutin);
        colony = new Colony("Colonie de la forêt", new ArrayList<>());
        ArrayList<SimulatorBuilding> buildings = new ArrayList<>();
        buildings.add(maleCabin);
        buildings.add(confectionery);
        SantaClaus santa = new SantaClaus();
        village = new SantaClaussVillage(santa, 500, 20, buildings, colony);
    }

    @Test
    void TestCharacterPerdPasNourritureSurTourImpair() {
        // Tour impair (tour 1) : ne doit pas perdre de faim
        lutin.losingFoodEveryTwoTurn(1, confectionery);

        assertEquals(100, lutin.getHungerMeter(), "La faim ne doit pas baisser sur un tour impair.");
        assertEquals(maleCabin, lutin.getCurrentBuilding(), "Le personnage doit rester dans son bâtiment.");
    }

    @Test
    void testCharacterPerdDeLaNourritureChaqueDeuxTours() {
        // Tour pair (tour 2) : perd 8 points de faim (100 -> 92), reste > 10 donc ne bouge pas
        lutin.losingFoodEveryTwoTurn(2, confectionery);

        assertEquals(92, lutin.getHungerMeter(), "La faim doit diminuer de 8 points sur un tour pair.");
        assertEquals(maleCabin, lutin.getCurrentBuilding(), "Le personnage ne doit pas encore aller à la Confectionery.");
    }

    @Test
    void testCharacterMovesToConfectioneryWhenStarving() {
        // On place sa faim à 18 : après -8 au tour 2, elle passe à 10 (<= 10)
        lutin.setHungerMeter(18);

        lutin.losingFoodEveryTwoTurn(2, confectionery);

        assertEquals(10, lutin.getHungerMeter(), "La faim doit être descendue à 10.");
        assertEquals(confectionery, lutin.getCurrentBuilding(), "Le personnage affamé doit se déplacer vers la Confectionery.");
        assertTrue(confectionery.contains(lutin), "La Confectionery doit contenir le personnage.");
        assertFalse(maleCabin.contains(lutin), "Le bâtiment d'origine ne doit plus contenir le personnage.");
    }

    @Test
    void testCharacterNeSeDeplacePasSiConfectionnaryEstNul() {
        // On remplit la Confectionery (capacité max = 5)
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
        System.out.println("Avant -> faim=" + lutin.getHungerMeter() + ", building=" + lutin.getCurrentBuilding());

        village.updateCharacterHungerMeter(2);

        System.out.println("Après -> faim=" + lutin.getHungerMeter() + ", building=" + lutin.getCurrentBuilding());
        assertEquals(8, lutin.getHungerMeter());
        assertEquals(confectionery, lutin.getCurrentBuilding(), "Le village doit déclencher le déplacement vers la Confectionery.");
    }
}