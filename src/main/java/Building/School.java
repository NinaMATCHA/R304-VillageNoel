package Building;

import Characters.SimulatorCharacter;
import java.util.ArrayList;

public class School extends SimulatorBuilding{


    public School(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    /**
     * Méthode qui verifie si le personnage peut etre accepte dans le batiment
     * @param character
     * @return true
     */
    @Override
    public boolean canAccept(SimulatorCharacter character) {
        return true;
    }

    /**
     * Méthode qui fait faire l'activite du personnage en question qui est dedans
     */
    public void doActivity() {
        ArrayList<SimulatorCharacter> charactersPresent = getPresentCharacters();
        for (int i = 0; i < getCurrentCapacity(); i++) {
            charactersPresent.get(i).doActivity();
            charactersPresent.get(i).setMagic(charactersPresent.get(i).getMagic() + 10);
        }
    }

}
