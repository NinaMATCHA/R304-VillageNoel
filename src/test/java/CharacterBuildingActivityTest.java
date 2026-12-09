import Building.Cleanliness;
import Building.Office;
import Building.Playground;
import Building.School;
import Building.Shop;
import Building.Cabins.MaleCabin;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CharacterBuildingActivityTest {

    private Lutin createLutinInCabin() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 100, 20, 0);
        new MaleCabin(40, 5, Cleanliness.CORRECT).welcomeCharacter(lutin);
        return lutin;
    }

    @Test
    void moveDansUneAireDeJeuxFaitJouerEtAugmenteLaMagie() {
        Lutin lutin = createLutinInCabin();
        Playground playground = new Playground(80, 5, Cleanliness.CORRECT);

        lutin.move(playground);

        assertEquals(30, lutin.getMagic());
        assertEquals(playground, lutin.getCurrentBuilding());
    }

    @Test
    void moveDansUneEcoleFaitFaireUneActiviteEtAugmenteLaMagie() {
        Lutin lutin = createLutinInCabin();
        School school = new School(60, 5, Cleanliness.CORRECT);

        lutin.move(school);

        assertEquals(30, lutin.getMagic());
        assertEquals(school, lutin.getCurrentBuilding());
    }

    @Test
    void moveDansUnMagasinFaitFaireUneActiviteEtAugmenteLaMagie() {
        Lutin lutin = createLutinInCabin();
        Shop shop = new Shop(40, 5, Cleanliness.CORRECT);

        lutin.move(shop);

        assertEquals(30, lutin.getMagic());
        assertEquals(shop, lutin.getCurrentBuilding());
    }

    @Test
    void moveDansUnBureauDeclencheLeTravailSansChangerLaMagie() {
        Lutin lutin = createLutinInCabin();
        Office office = new Office(40, 5, Cleanliness.CORRECT);

        lutin.move(office);

        assertEquals(20, lutin.getMagic());
        assertEquals(office, lutin.getCurrentBuilding());
    }

    @Test
    void epuisementNeFaitPlusPerdreDeMagie() {
        Lutin lutin = new Lutin("Pipo", Gender.M, 120, 100, 0, 20, 0);

        lutin.gettingTiredEveryTwoTurns(2, null, null);

        assertEquals(20, lutin.getMagic());
    }
}
