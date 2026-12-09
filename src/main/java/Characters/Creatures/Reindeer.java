package Characters.Creatures;

public class Reindeer extends Creature {
    public Reindeer(String name, Gender gender, int age, int hungerMeter, int tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Reindeer");
    }
}
