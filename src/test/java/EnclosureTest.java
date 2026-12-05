import Building.Cleanliness;
import Building.Enclosure;
import Characters.Creatures.Reindeer;
import Characters.Humanoids.Elf;
import Characters.SimulatorCharacter;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import static org.junit.jupiter.api.Assertions.*;

public class EnclosureTest {

    @Test
    void placeUneCreatureDansEnclosure() {
        Reindeer renneTest = new Reindeer(
                "Rudolf",
                SimulatorCharacter.Gender.F,
                8,
                0,
                false,
                40
        );

        Elf elfTest = new Elf(
          "Marc",
          SimulatorCharacter.Gender.M,
          104,
          0,
          false,
          25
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
    void placeUnHumanoidDansEnclosure_LeveWelcomeCharacterException() {
        Elf elfTest = new Elf(
                "Marc",
                SimulatorCharacter.Gender.M,
                104,
                0,
                false,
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
}