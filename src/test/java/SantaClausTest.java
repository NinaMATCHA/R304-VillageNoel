import Building.Cleanliness;
import Building.Cabins.MaleCabin;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SantaClausTest {

    @Test
    void moveCharacter_leveUneExceptionSiUnBatimentEstNull() {
        SantaClaus santa = SantaClaus.getInstance();

        assertThrows(InvalidActionException.class,
                () -> santa.moveCharacter(null, null, null));
    }

    @Test
    void askCleanService_nettoieUnBatimentSaleEtVide() {
        SantaClaus santa = SantaClaus.getInstance();
        MaleCabin cabin = new MaleCabin(40, 5, Cleanliness.MAUVAIS);

        santa.askCleanService(cabin);

        assertEquals(Cleanliness.BON, cabin.getCleanliness());
    }

    @Test
    void askCleanService_neNettoiePasUnBatimentSaleOccupe() {
        SantaClaus santa = SantaClaus.getInstance();
        MaleCabin cabin = new MaleCabin(40, 5, Cleanliness.MAUVAIS);
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 100, 10, 0);
        cabin.welcomeCharacter(lutin);

        santa.askCleanService(cabin);

        assertEquals(Cleanliness.MAUVAIS, cabin.getCleanliness());
    }

    @Test
    void askCleanService_signaleQuandLeBatimentEstDejaPropre() {
        SantaClaus santa = SantaClaus.getInstance();
        MaleCabin cabin = new MaleCabin(40, 5, Cleanliness.CORRECT);

        santa.askCleanService(cabin);

        assertEquals(Cleanliness.CORRECT, cabin.getCleanliness());
    }
}