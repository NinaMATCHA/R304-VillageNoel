package Characters.Humanoids;

import Characters.SimulatorCharacter;
import Utils.TurnMessages;
import Abilities.Entertainable;
import Abilities.Worker;
import Building.SimulatorBuilding;
import Building.Workshop;
import java.util.Random;
import java.util.ArrayList;

import static Utils.Generate.rd;

public class Lutin extends Humanoid implements Worker, Entertainable {

    private int prankTurnsLeft;
    private static final int TRANSFORMATION_CHANCE = 10;
    private static final int PRANK_DURATION = 3;

    public Lutin(String name, Gender gender, int age, int hungerMeter, int tirednessMeter, int magic, int prankTurnsLeft) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Lutin");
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
     */
    public void updateTransformation() {
        if (isPrankster()) {
            prankTurnsLeft--;

            if (prankTurnsLeft == 0) {
                TurnMessages.add(TurnMessages.Category.FARCES, getName() + " redevient un lutin normal.");
            }
        } else if (rd(100) < TRANSFORMATION_CHANCE) {
            prankTurnsLeft = PRANK_DURATION;
            TurnMessages.add(TurnMessages.Category.FARCES, getName() + " est devenu un lutin prankeur !");
        }
    }

    public void doPrank(SimulatorBuilding building) {
        if (!isPrankster()) {
            return;
        }

        Prank[] pranks = Prank.values();
        Prank prank = pranks[new Random().nextInt(pranks.length)];
        TurnMessages.add(TurnMessages.Category.FARCES, getName() + " fait une farce... : " + prank.getLabel());

        ArrayList<SimulatorCharacter> characterPresentInBuilding = building.getPresentCharacters();

        for (int i = 0; i < building.getCurrentCapacity(); i++) {
            SimulatorCharacter c = characterPresentInBuilding.get(i);
            if (c == this) {
                continue;
            }
            if (c instanceof Humanoid) {
                if (!(building instanceof Workshop)) {
                    c.setMagic(c.getMagic() + prank.getPower());
                }
            } else {
                c.setMagic(Math.max(0, c.getMagic() - prank.getPower()));
            }
        }
    }
}
