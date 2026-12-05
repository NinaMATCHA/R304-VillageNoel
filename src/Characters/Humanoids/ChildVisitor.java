package Characters.Humanoids;

import Abilities.Entertainable;

public class ChildVisitor extends Humanoid implements Entertainable {

    public ChildVisitor(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("EnfantVisiteur");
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
