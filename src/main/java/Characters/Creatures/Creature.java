package Characters.Creatures;

import Abilities.Entertainable;
import Abilities.Worker;
import Building.SimulatorBuilding;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;

import static Utils.Generate.rd;

public abstract class Creature extends SimulatorCharacter implements Worker, Entertainable {

    public Creature() {
        super();
    }

    public Creature(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Creature");
    }
}
