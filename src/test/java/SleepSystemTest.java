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
        assertEquals(14, lutin.getTirednessMeter());
    }

    @Test
    void gettingTiredEveryTwoTurns_neDescendPasSousZero() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 4, 10, 0);

        lutin.gettingTiredEveryTwoTurns(2, null, null);

        assertEquals(0, lutin.getTirednessMeter());
        assertTrue(lutin.sleep());
    }

    @Test
    void doActivity_refuseUneActiviteQuandLePersonnageDort() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 0, 20, 0);

        assertFalse(lutin.doActivity());
        assertEquals(10, lutin.changeMagic(20));
    }
}
