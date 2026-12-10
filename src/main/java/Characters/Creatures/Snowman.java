package Characters.Creatures;

import Building.SimulatorBuilding;
import Utils.TurnMessages;


public class Snowman extends Creature {
    private static final int MAX_TURNS_INDOOR = 3;
    private int turnsIndoors;
    private boolean alive;

    public Snowman(String name, Gender gender, int age, int hungerMeter, int tirednessMeter, int magic, int turnsIndoors, boolean alive) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("BonhommeDeNeige");
        this.turnsIndoors = 0;
        this.alive = true;
    }

    public boolean isAlive() {
        return alive;
    }

    /**
     * Compte le temps passé en intérieur,
     * et fait fondre le bonhomme de neige s'il y reste trop longtemps.
     * @param building le bâtiment où se trouve le bonhomme de neige
     * @return true si le bonhomme de neige vient de fondre
     */
    public boolean killSnowman(SimulatorBuilding building) {
        if (!alive || building == null) {
            return false;
        }

        if (!building.isIndoor()) {
            turnsIndoors = 0;
            return false;
        }

        turnsIndoors++;
        if (turnsIndoors < MAX_TURNS_INDOOR) {
            TurnMessages.add(TurnMessages.Category.PERSONNAGES, "Le bonhomme de neige " + getName() + " commence a fondre (" + turnsIndoors + " / " + MAX_TURNS_INDOOR + ")");
            return false;
        }

        alive = false;
        building.removeCharacter(this);
        TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " a fondu.");
        return true;
    }
}
