package Characters.Creatures;

import Abilities.Entertainable;
import Abilities.Worker;

public class NorthSpirit extends Creature implements Worker, Entertainable {

    public NorthSpirit(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }
}
