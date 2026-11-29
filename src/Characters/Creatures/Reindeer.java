package Characters.Creatures;

import Abilities.Entertainable;
import Abilities.Worker;

public class Reindeer extends Creature implements Worker, Entertainable {

    public Reindeer(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }
}
