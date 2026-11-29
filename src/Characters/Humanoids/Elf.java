package Characters.Humanoids;

import Abilities.Worker;
import Building.SimulatorBuilding;
import Building.Workshops;
import Characters.Creatures.Creature;
import Characters.SimulatorCharacter;

public class Elf extends Humanoid implements Worker {

    public Elf(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }
}