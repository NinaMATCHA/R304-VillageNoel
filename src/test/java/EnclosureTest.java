import Building.Cleanliness;
import Building.Confectionery;
import Building.Enclosure;
import Building.Playground;
import Building.School;
import Characters.Creatures.Reindeer;
import Characters.Humanoids.Elf;
import Characters.SimulatorCharacter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnclosureTest {

    @Test
    void placeUneCreatureDansEnclosure() {
        Reindeer renneTest = new Reindeer(
                "Rudolf",
                SimulatorCharacter.Gender.F,
                8,
                0,
                100,
                40
        );

        Enclosure enclosure = new Enclosure(
          25,
          2,
          Cleanliness.CORRECT,
         true
        );

        // Teste si le renne peut entrer
        assertTrue(enclosure.welcomeCharacter(renneTest));

        // Test si le renne est bien dans l'enclos
        assertTrue(enclosure.contains(renneTest));

        // La capacité doit augmenter
        assertEquals(1, enclosure.getCurrentCapacity());
    }

    @Test
    void placeUnHumanoidDansEnclosure() {
        Elf elfTest = new Elf(
                "Marc",
                SimulatorCharacter.Gender.M,
                104,
                0,
                100,
                25
        );

        Enclosure enclosure = new Enclosure(
                25,
                2,
                Cleanliness.CORRECT,
                true
        );

        assertFalse(enclosure.contains(elfTest));


        // L'enclos a comme capacité 0
        assertEquals(0, enclosure.getCurrentCapacity());
    }

    @Test
    void unRennePeutSeDeplacerVersEcoleConfiserieEtAireDeJeux() {
        Reindeer renne = new Reindeer("Rudolf", SimulatorCharacter.Gender.M, 8, 100, 100, 40);
        Enclosure enclosure = new Enclosure(25, 2, Cleanliness.CORRECT, true);
        School school = new School(60, 4, Cleanliness.CORRECT);
        Confectionery confectionery = new Confectionery(50, 4, Cleanliness.BON);
        Playground playground = new Playground(80, 4, Cleanliness.CORRECT);
        enclosure.welcomeCharacter(renne);

        renne.move(school);
        assertTrue(school.contains(renne));
        assertFalse(enclosure.contains(renne));

        renne.move(confectionery);
        assertTrue(confectionery.contains(renne));
        assertFalse(school.contains(renne));

        renne.move(playground);
        assertTrue(playground.contains(renne));
        assertFalse(confectionery.contains(renne));
    }
}