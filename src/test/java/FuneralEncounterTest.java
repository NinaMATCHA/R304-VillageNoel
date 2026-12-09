import Building.Cabins.MaleCabin;
import Building.Cleanliness;
import Building.SimulatorBuilding;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Creatures.Werewolves.AlphaCouple;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.AgeCat;
import Characters.Creatures.Werewolves.Rank;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter;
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
        lutin1 = new Lutin("Pipo", Gender.M, 120, 100, true, 80, 0);
        lutin2 = new Lutin("Lulu", Gender.M, 110, 100, false, 50, 0);
        cabin = new MaleCabin(60.0, 6, Cleanliness.BON);
        village = new SantaClaussVillage(
                null,
                new ArrayList<SimulatorCharacter>() {{ add(lutin1); add(lutin2); }},
                500.0,
                50,
                new ArrayList<SimulatorBuilding>() {{ add(cabin); }},
                new Colony("Colonie de la forêt", new ArrayList<Pack>() {{ add(new Pack( new AlphaCouple(
                        new Werewolf("Fenrir", Gender.M, 200, 100, false, 50,
                                AgeCat.ADULT, 20, 5, Rank.BETA, 2, null),
                        new Werewolf("Skoll", Gender.F, 180, 100, false, 50,
                                AgeCat.YOUNG, 15, 2, Rank.GAMMA, 2, null)
                ),new ArrayList<Werewolf>())); }}
        ));
    }

    @Test
    void testRencontreFunebreRetireVictimeEtBaisseMagieDesTemoins() {
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(lutin2);
        assertEquals(2, cabin.getCurrentCapacity(), "Les deux lutins sont entrés.");

        for (int turn = 8; turn <= 800 && cabin.contains(lutin1); turn += 8) {
            village.funeralEncounter(turn);
        }

        assertEquals(1, cabin.getCurrentCapacity(), "La victime doit être retirée du bâtiment.");
        assertEquals(1, village.countPeople(), "La victime doit être retirée du village.");
        assertEquals(20, lutin2.getMagic(), "Le témoin doit perdre 30 points de magie (50 - 30 = 20).");
    }

    @Test
    void testMagieTemoinPlafonneeAZero() {
        Lutin fragileWitness = new Lutin("Tim", Gender.M, 90, 100, false, 15, 0);
        cabin.welcomeCharacter(lutin1);
        cabin.welcomeCharacter(fragileWitness);

        for (int turn = 8; turn <= 800 && cabin.contains(lutin1); turn += 8) {
            village.funeralEncounter(turn);
        }

        assertFalse(cabin.contains(lutin1));
        assertEquals(0, fragileWitness.getMagic(), "La magie d'un témoin ne doit pas descendre sous 0.");
    }
}