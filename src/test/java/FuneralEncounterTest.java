import Building.Cabins.MaleCabin;
import Building.Cleanliness;
import Building.SimulatorBuilding;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Creatures.Werewolves.Werewolf.AgeCat;
import Characters.Creatures.Werewolves.Werewolf.Rank;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la méthode funeralEncounter(SimulatorBuilding, int) de SantaClaussVillage.
 */
public class FuneralEncounterTest {

    private SantaClaussVillage village;
    private MaleCabin cabin;
    private Werewolf wolf1;
    private Werewolf wolf2;
    private Lutin lutin1;
    private Lutin lutin2;

    @BeforeEach
    void setUp() {
        cabin = new MaleCabin(60.0, 6, Cleanliness.BON);
        village = new SantaClaussVillage(
                null,
                500.0,
                50,
                new SimulatorBuilding[]{cabin},
                new ArrayList<Colony>()
        );

        wolf1 = new Werewolf("Fenrir", Gender.M, 200, 100, false, 50,
                AgeCat.ADULT, 20, 5, Rank.BETA, 2, null);
        wolf2 = new Werewolf("Skoll", Gender.M, 180, 100, false, 50,
                AgeCat.YOUNG, 15, 2, Rank.GAMMA, 2, null);
        lutin1 = new Lutin("Pipo", Gender.M, 120, 100, true, 80, 0);
        lutin2 = new Lutin("Lulu", Gender.M, 110, 100, false, 50, 0);
    }

    @Test
    void testNeDeclencheRienSiTourNonMultipleDe8() {
        cabin.forceEnter(wolf1);
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(lutin2);

        village.funeralEncounter(cabin, 7);

        assertEquals(3, cabin.getCurrentCapacity());
        assertTrue(cabin.contains(lutin1));
        assertTrue(cabin.contains(lutin2));
        assertEquals(80, lutin1.getMagic());
        assertEquals(50, lutin2.getMagic());
    }

    @Test
    void testPasDeCannibalismeEntreLoups() {
        cabin.forceEnter(wolf1);
        cabin.forceEnter(wolf2);

        village.funeralEncounter(cabin, 8);

        assertEquals(2, cabin.getCurrentCapacity(), "Un loup ne doit pas dévorer un autre loup.");
        assertTrue(cabin.contains(wolf1));
        assertTrue(cabin.contains(wolf2));
    }

    @Test
    void testRienSiAucunWerewolfPresent() {
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(lutin2);

        village.funeralEncounter(cabin, 8);

        assertEquals(2, cabin.getCurrentCapacity());
        assertEquals(80, lutin1.getMagic());
        assertEquals(50, lutin2.getMagic());
    }

    @Test
    void testRencontreFunebreRetireVictimeEtBaisseMagieDesTemoins() {
        cabin.forceEnter(wolf1);
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(lutin2);

        for (int turn = 8; turn <= 800 && cabin.contains(lutin1); turn += 8) {
            village.funeralEncounter(cabin, turn);
        }

        assertFalse(cabin.contains(lutin1), "La victime doit être retirée du bâtiment.");
        assertTrue(cabin.contains(lutin2), "Le témoin doit rester dans le bâtiment.");
        assertTrue(cabin.contains(wolf1), "Le loup doit rester dans le bâtiment.");
        assertEquals(20, lutin2.getMagic(), "Le témoin doit perdre 30 points de magie (50 - 30 = 20).");
        assertEquals(2, cabin.getCurrentCapacity());
    }

    @Test
    void testMagieTemoinPlafonneeAZero() {
        Lutin fragileWitness = new Lutin("Tim", Gender.M, 90, 100, false, 15, 0);
        cabin.forceEnter(wolf1);
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(fragileWitness);

        for (int turn = 8; turn <= 800 && cabin.contains(lutin1); turn += 8) {
            village.funeralEncounter(cabin, turn);
        }

        assertFalse(cabin.contains(lutin1));
        assertEquals(0, fragileWitness.getMagic(), "La magie d'un témoin ne doit pas descendre sous 0.");
    }
}