package Characters.Creatures;
import Abilities.Entertainable;
import Abilities.Worker;
import Building.SimulatorBuilding;

public class Snowman extends Creature {
    private static final int MAX_TURNS_INDOOR = 3;
    private int turnsIndoors;
    private boolean alive;

    public Snowman(String name, Gender gender, String race, int age, int hungerMeter, boolean tirednessMeter, int magic, int turnsIndoors, boolean alive) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("BonhommeDeNeige");
        this.turnsIndoors = 0;
        this.alive = true;
    }

    public boolean isAlive() {
        return alive;
    }

    /**
     * À appeler à chaque tour. Compte le temps passé en intérieur,
     * et fait fondre le bonhomme de neige s'il y reste trop longtemps.
     * @param building le bâtiment où se trouve le bonhomme de neige
     * @return true si le bonhomme de neige vient de fondre
     */
    public boolean killSnowman(SimulatorBuilding building) {
        // TODO : Tue les bonshommes de neige vivant s'ils restent trop longtemps dans un bâtiment à l'intérieur
        if (!alive) {
            return false;
        }

        if (!building.isIndoor()) {
            turnsIndoors = 0;
            return false;
        }

        turnsIndoors++;
        if (turnsIndoors < MAX_TURNS_INDOOR) {
            System.out.println("Le bonhomme de neige " + getName() + " commence à fondre (" + turnsIndoors + " / " + MAX_TURNS_INDOOR + ")");
            return false;
        }

        alive = false;
        building.removeCharacter(this);
        System.out.println(getName() + " a fondu...");
        return true;
    }
}
