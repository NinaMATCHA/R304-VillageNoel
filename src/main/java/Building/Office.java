package Building;

import Characters.Humanoids.Elf;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import java.util.ArrayList;


/**
 * Classe représentant un bureau de poste des elfs, seul les elfs peuvent y travailler
 */
public class Office extends SimulatorBuilding {

    public Office(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    /**
     * Méthode qui verifie si le personnage peut etre accepte dans le batiment
     * @param character
     * @return
     */
    @Override
    public boolean canAccept(SimulatorCharacter character) {
        return character instanceof Humanoid;
    }

    /**
     * Méthode qui fait faire travailler
     */
    public void workEveryone() {
        ArrayList<SimulatorCharacter> charactersPresent = getPresentCharacters();
        for (int i = 0; i < getCurrentCapacity(); i++) {
            if (charactersPresent.get(i) instanceof Elf) {
                ((Elf) charactersPresent.get(i)).work();
            }
        }
    }
}