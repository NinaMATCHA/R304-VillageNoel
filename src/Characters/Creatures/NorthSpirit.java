package Characters.Creatures;

public class NorthSpirit extends Creature {

    public NorthSpirit(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("NorthSpirit");
    }
}
