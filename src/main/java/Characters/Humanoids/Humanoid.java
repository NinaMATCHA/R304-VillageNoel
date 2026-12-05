package Characters.Humanoids;

import Characters.SimulatorCharacter;

public abstract class Humanoid extends SimulatorCharacter {

    public Humanoid() {
        super();
    }

    public Humanoid(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Humanoide");
    }

    /**
     * Méthode qui vérifie si c'est une créature
     * @return false
     */
    public boolean isCreature() {
        return false;
    }
}
