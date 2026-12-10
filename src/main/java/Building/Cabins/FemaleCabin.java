package Building.Cabins;

import Building.Cleanliness;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;

public non-sealed class FemaleCabin extends Cabin {

    public FemaleCabin(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    /**
     * Méthode qui verifie si le personnage peut etre accepte dans le bâtiment
     * @param character
     * @return true ou false selon les cas
     */
    @Override
    public boolean canAccept(SimulatorCharacter character) {
        return (character instanceof Humanoid && character.getGender().equals(SimulatorCharacter.Gender.F));
    }

}
