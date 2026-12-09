import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SantaClausTest {

    @Test
    void moveCharacter_leveUneExceptionSiUnBatimentEstNull() {
        SantaClaus santa = SantaClaus.getInstance();

        assertThrows(InvalidActionException.class,
                () -> santa.moveCharacter(null, null, null));
    }
}