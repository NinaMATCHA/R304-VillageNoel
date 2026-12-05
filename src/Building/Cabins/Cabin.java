package Building.Cabins;

import Building.Cleanliness;
import Building.SimulatorBuilding;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;
import Building.Cleanliness;
import Building.SimulatorBuilding;

public class Cabin extends SimulatorBuilding {

    public Cabin(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    @Override
    public boolean canAccept(SimulatorCharacter character) {
        return character instanceof Humanoid;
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
