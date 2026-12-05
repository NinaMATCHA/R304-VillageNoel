package Characters.Creatures;

public class Snowman extends Creature {

    public Snowman(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, "Snowman", age, hungerMeter, tirednessMeter, magic);
    }

    //  tue les bonshommes de neige vivant si ils restent trop longtemps dans un bâtiment à l'intérieur
}
