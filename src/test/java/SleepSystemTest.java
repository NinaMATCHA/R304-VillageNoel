import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SleepSystemTest {

    @Test
    void sleep_retourneFalseQuandLePersonnageEstEncoreEveille() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 1, 10, 0);

        assertFalse(lutin.sleep());
    }

    @Test
    void sleep_retourneTrueQuandLaFatigueAtteintZero() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 0, 10, 0);

        assertTrue(lutin.sleep());
    }

    @Test
    void gettingTiredEveryTwoTurns_diminueLaFatigueUniquementAuxToursPairs() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 20, 10, 0);

        lutin.gettingTiredEveryTwoTurns(1, null, null);
        assertEquals(20, lutin.getTirednessMeter());

        lutin.gettingTiredEveryTwoTurns(2, null, null);
        assertTrue(lutin.getTirednessMeter() >= 1 && lutin.getTirednessMeter() <= 20,
                "La fatigue doit diminuer d'une valeur aléatoire entre 0 et 19.");
    }

    @Test
    void gettingTiredEveryTwoTurns_neDescendPasSousZero() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 4, 10, 0);

        lutin.gettingTiredEveryTwoTurns(2, null, null);

        assertTrue(lutin.getTirednessMeter() >= 0 && lutin.getTirednessMeter() <= 4,
                "La fatigue ne doit pas devenir négative.");
    }

    @Test
    void doActivity_refuseUneActiviteQuandLePersonnageDort() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 0, 20, 0);

        assertFalse(lutin.doActivity());
        assertEquals(10, lutin.changeMagic(20));
    }
}
