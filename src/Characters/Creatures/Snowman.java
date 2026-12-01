package Characters.Creatures;

import Abilities.Entertainable;
import Abilities.Worker;

public class Snowman extends Creature {

    public Snowman(String name, Gender gender, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, race, age, hungerMeter, tirednessMeter, magic);
    }

    //  tue les bonshommes de neige vivant si ils restent trop longtemps dans un bâtiment à l'intérieur
}
