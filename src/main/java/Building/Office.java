package Building;

import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import java.util.ArrayList;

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
            charactersPresent.get(i).doActivity();
        }
    }
}