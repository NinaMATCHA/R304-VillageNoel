package Characters.Humanoids;

import Abilities.Worker;

public class Fairy extends Humanoid implements Worker {

    public Fairy(String name, Gender gender, int age, int hungerMeter, int tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Fée de Noel");
    }
}