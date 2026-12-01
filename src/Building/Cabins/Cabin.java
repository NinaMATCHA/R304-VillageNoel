package Building;

import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;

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
