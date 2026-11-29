package Characters.Humanoids;

import Characters.SimulatorCharacter;

public abstract class Humanoid extends SimulatorCharacter {

    public Humanoid() {
        super();
    }

    public Humanoid(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }

    /**
     * Méthode qui vérifie si c'est une créature
     * @return false
     */
    public boolean isCreature() {
        return false;
    }
}
