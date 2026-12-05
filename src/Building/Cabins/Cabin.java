package Building.Cabins;

import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;
import Building.Cleanliness;
import Building.SimulatorBuilding;

public class Cabin extends SimulatorBuilding {

    public Cabin(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    /**
     * Méthode qui fait faire dormir tout le monde
     */
    public void sleepEveryone() {
        SimulatorCharacter[] charactersPresent = getPresentCharacters();
        for (int i = 0; i < getCurrentCapacity(); i++) {
            charactersPresent[i].sleep();
        }
    }
}
