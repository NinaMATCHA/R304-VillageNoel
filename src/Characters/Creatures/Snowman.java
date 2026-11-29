package Characters.Creatures;

import Abilities.Entertainable;
import Abilities.Worker;

public class Snowman extends Creature implements Worker, Entertainable {

    public Snowman(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }

    //  tue les bonshommes de neige vivant si ils restent trop longtemps dans un bâtiment à l'intérieur
}
