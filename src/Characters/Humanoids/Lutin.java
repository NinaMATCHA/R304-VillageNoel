package Characters.Humanoids;

import Abilities.Entertainable;
import Abilities.Worker;
import Building.SimulatorBuilding;
import Building.SimulatorBuilding;
import Building.Workshops;
import Characters.SimulatorCharacter;

import javax.sql.rowset.serial.SQLOutputImpl;
import java.util.Random;

public class Lutin extends Humanoid implements Worker, Entertainable {

    private int prankTurnsLeft;

    private static final int TRANSFORMATION_CHANCE = 10;
    private static final int PRANK_DURATION = 3;

    public Lutin(String name, Gender gender, String race, int age, int hungerMeter, boolean tirednessMeter, int magic, int prankTurnsLeft) {
        super(name, gender, race, age, hungerMeter, tirednessMeter, magic);
        this.prankTurnsLeft = 0;
    }

    /**
     * Méthode qui vérifie si un lutin est prankeur
     * @return True tant que le nombre de tour est > 0
     */
    public boolean isPrankster() {
        return prankTurnsLeft > 0;
    }

    /**
     * Méthode qui transforme un lutin ou update la transformation
     * @param random
     */
    public void updateTransformation(Random random) {
        if (isPrankster()) {
            prankTurnsLeft--;

            if (prankTurnsLeft == 0) {
                System.out.println(getName() + " redevient un lutin normal.");
            }
        } else if (random.nextInt(100) < TRANSFORMATION_CHANCE) {
            prankTurnsLeft = PRANK_DURATION;
            System.out.println(getName() + " est devenu un lutin prankeur !");
        }
    }

    public void doPrank(SimulatorBuilding building) {
        if (!isPrankster()) {
            return;
        }

        Prank[] pranks = Prank.values();
        Prank prank = pranks[new Random().nextInt(pranks.length)];
        System.out.println(getName() + " fait une farce... : " + prank.getLabel());

        SimulatorCharacter[] characterPresentInBuilding = building.getPresentCharacters();

        for (int i = 0; i < building.getCurrentCapacity(); i++) {
            SimulatorCharacter c = characterPresentInBuilding[i];
            if (c == this) {
                continue;
            }
            if (c instanceof Humanoid) {
                if (!(building instanceof Workshops)) {
                    c.setMagic(c.getMagic() + prank.getPower());
                }
            } else {
                c.setMagic(Math.max(0, c.getMagic() - prank.getPower()));
            }
        }
    }
}
