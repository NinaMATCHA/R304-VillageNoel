package Characters.Humanoids;

import Abilities.Entertainable;

public class ChildVisitor extends Humanoid implements Entertainable {

    public ChildVisitor(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, sexe, race, age, hungerMeter, tirednessMeter, magic);
    }

    /**
     * Méthode qui fait jouer les personnages
     */
    @Override
    public void play() {
        System.out.print(getName() + " Le " + getRace() + " se divertit.");
        setMagic(getMagic() + 30);
    }
}
