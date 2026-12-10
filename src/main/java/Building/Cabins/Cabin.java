package Building.Cabins;

import Building.Cleanliness;
import Building.SimulatorBuilding;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import java.util.ArrayList;

public sealed class Cabin extends SimulatorBuilding permits FemaleCabin, MaleCabin {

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
        ArrayList<SimulatorCharacter> charactersPresent = getPresentCharacters();
        for (int i = 0; i < getCurrentCapacity(); i++) {
            charactersPresent.get(i).sleep();
        }
    }
}
