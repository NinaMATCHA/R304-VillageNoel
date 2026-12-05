import Building.*;
import Characters.Humanoids.ChildVisitor;
import Characters.Humanoids.Elf;
import Characters.SimulatorCharacter;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    @Test
    void placeUnPersonnageDansSantaClausHouse() {

        SantaClausHouse santaClausHouse = new SantaClausHouse(
                200,
                0,
                Cleanliness.CORRECT
        );

        Elf nina = new Elf("nina",
                SimulatorCharacter.Gender.F,
                21,
                0,
                false,
                9999
        );

        // L'elf ne peut pas rentrer dans la maison du Père Noël
        InvalidWelcomeCharacterException invalidWelcomeCharacterException = assertThrows(
          InvalidWelcomeCharacterException.class, () -> santaClausHouse.welcomeCharacter(nina)
        );

        assertEquals(0, santaClausHouse.getCurrentCapacity());
    }

    // Personne ne peux rentrer dans la bell tower
    @Test
    void placeUnPersonnageDansBellTower() {

        BellTower bellTower = new BellTower(
                80.0,
                Cleanliness.CORRECT
        );

        Elf adam = new Elf(
                "adam",
                SimulatorCharacter.Gender.M,
                19,
                0,
                false,
                0
        );

        InvalidWelcomeCharacterException invalidWelcomeCharacterException = assertThrows(
          InvalidWelcomeCharacterException.class, () -> bellTower.welcomeCharacter(adam)
        );

        assertEquals(0, bellTower.getCurrentCapacity());
    }

    @Test
    void BellTowerDonneBonneHeure() {

        BellTower bellTower = new BellTower(
            80.0,
            Cleanliness.CORRECT
        );

        // Vérifie l'heure initial
        assertEquals("08:00", bellTower.getTime());

        // Ajout de 30 minutes
        bellTower.updateTime(45);
        assertEquals("08:45", bellTower.getTime());

        // Ajout de 215 minutes
        bellTower.updateTime(215);
        assertEquals("12:20", bellTower.getTime());

        // Passage après minuit
        bellTower.updateTime(12 * 60);
        assertEquals("00:20", bellTower.getTime());
    }

    @Test
    void NettoyerBatimentQuandVideEtMauvaisEtat() {

        Confectionery confectionery = new Confectionery(
          55.0,
          10,
          Cleanliness.MAUVAIS
        );

        assertTrue(confectionery.canBeCleanUp());

        confectionery.cleanUp();

        assertEquals(Cleanliness.BON, confectionery.getCleanliness());
        assertFalse(confectionery.canBeCleanUp());
    }

    @Test
    void NeNettoiePasSiPersonnagePresent() {

        Confectionery confectionery = new Confectionery(
                55.0,
                10,
                Cleanliness.MAUVAIS
        );

        Elf matteo = new Elf(
                "matteo",
                SimulatorCharacter.Gender.M,
                19,
                0,
                false,
                20
        );

        confectionery.welcomeCharacter(matteo);

        assertFalse(confectionery.canBeCleanUp());

        InvalidCleanException invalidCleanException = assertThrows(
                InvalidCleanException.class, confectionery::cleanUp
        );

        assertEquals(Cleanliness.MAUVAIS, confectionery.getCleanliness());
    }

    @Test
    void TestRetirePersonnageDeBatiment() {

        Confectionery confectionery = new Confectionery(
                55.0,
                10,
                Cleanliness.CORRECT
        );

        ChildVisitor den = new ChildVisitor(
                "den",
                SimulatorCharacter.Gender.M,
                20,
                0,
                false,
                20
        );

        assertTrue(confectionery.welcomeCharacter(den));
        confectionery.removeCharacter(den);
        assertEquals(0, confectionery.getCurrentCapacity());

        InvalidRemoveCharacterException invalidRemoveCharacterException = assertThrows(
                InvalidRemoveCharacterException.class, () -> confectionery.removeCharacter(den)
        );
    }
}