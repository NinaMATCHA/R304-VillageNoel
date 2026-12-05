import Building.Cleanliness;
import Building.Confectionery;
import Characters.Creatures.Snowman;
import Characters.SimulatorCharacter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnowManTest {

    @Test
    void killSnowman_ApresTropDeTempsAInterieur() {
        Snowman Olaf = new Snowman(
                "Olaf",
                SimulatorCharacter.Gender.M,
                "Bonhomme de neige",
                2,
                0,
                false,
                35,
                0,
                true
        );

        Confectionery batTest = new Confectionery(50, 5, Cleanliness.BON);
        batTest.welcomeCharacter(Olaf);

        Olaf.killSnowman(batTest);
        Olaf.killSnowman(batTest);
        assertTrue(Olaf.isAlive());

        Olaf.killSnowman(batTest);
        assertFalse(Olaf.isAlive());
        assertFalse(batTest.contains(Olaf));
    }
}
