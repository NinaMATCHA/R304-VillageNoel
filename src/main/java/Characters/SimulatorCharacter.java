package Characters;

import Building.Confectionery;
import Building.SimulatorBuilding;
import Building.StockRoom;
import Characters.Creatures.Werewolves.Werewolf;
import Food.Food;
import Food.FoodType;

/**
 * Class mère SimulatorCharacter qui recupère toutes les informations des characters
 * et leur fait faire des actions différentes
 *
 * @author Ewan FRANCOIS
 * @version 1.1
 */
public abstract class SimulatorCharacter {

    // --- ENUM ---
    public enum Gender {
        M,
        F
    }

    // --- VARIABLES ---
    private String name;
    private Gender gender;
    private String race;
    private int age;
    private int hungerMeter = 100;
    private boolean tirednessMeter;
    private int magic;

    private SimulatorBuilding currentBuilding;

    private static final int TURN_BEFORE_LOSING_FOOD = 2;

    // --- CONSTRUCTEURS ---
    public SimulatorCharacter() {
        this.name = "";
        this.gender = null;
        this.race = "";
        this.age = 0;
        this.tirednessMeter = false;
        this.magic = 0;
    }

    public SimulatorCharacter(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        this.name = name;
        this.gender = gender;
        this.race = "";
        this.age = age;
        this.hungerMeter = hungerMeter;
        this.tirednessMeter = tirednessMeter;
        this.magic = magic;
    }

    // --- GETTER ET SETTER ---
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }
    
    public String getRace() {
        return race;
    }
    
    public void setRace(String race) {
        this.race = race;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHungerMeter() {
        return hungerMeter;
    }

    public void setHungerMeter(int hungerMeter) {
        this.hungerMeter = hungerMeter;
    }

    public boolean isTirednessMeter() {
        return tirednessMeter;
    }

    public void setTirednessMeter(boolean tirednessMeter) {
        this.tirednessMeter = tirednessMeter;
    }

    public int getMagic() {
        return magic;
    }

    public void setMagic(int magic) {
        this.magic = magic;
    }

    public SimulatorBuilding getCurrentBuilding() {
        return currentBuilding;
    }

    public void setCurrentBuilding(SimulatorBuilding currentBuilding) {
        this.currentBuilding = currentBuilding;
    }

    // --- METHODES ---

    /**
     * Méthode qui fait les bruits des créatures
     * @param race
     */
    public void doNoise(String race) {
        System.out.println("Coucou, je suis " + getRace() + ", je m'appelle " + getName() + " et j'ai " + getAge());
    }

    /**
     * Méthode qui fait faire manger les personnages
     * @param food
     * @return true ou false selon les cas
     */
    public boolean eat(Food food) {
        if (sleep()) {
            System.out.println(getName() + " est entrain de dormir...");
            return false;
        }
        if (!(getCurrentBuilding() instanceof Confectionery)) {
            System.out.println(getName() + " n'est pas dans le magasin de bonbon pour s'alimenter.");
            return false;
        }
        if (food == null) {
            System.out.println(getName() + " n'a rien à manger.");
            return false;
        }

        int hungerGain = food.getValue();
        setHungerMeter(Math.min(100, getHungerMeter() + hungerGain));
        System.out.println(getName() + " mange " + food.getName() + " (faim : " + getHungerMeter() + ").");
        return true;
    }

    public boolean eat(Food food, int quantity) {
        if (quantity <= 0) {
            return false;
        }

        int eatenCount = 0;
        for (int i = 0; i < quantity; i++) {
            if (getHungerMeter() >= 100) {
                break; // Déjà rassasié
            }
            if (!eat(food)) {
                break; // S'arrête si endormi, hors Confectionery ou food == null
            }
            eatenCount++;
        }
        return eatenCount > 0;
    }

    /**
     * Méthode qui fait faire dormir les personnages
     * @return false ou true selon les cas
     */
    public boolean sleep() {
        if (isTirednessMeter()) {
            System.out.println(getName() + " s'endort...");
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Méthode qui fait faire les activités aux personnages
     * @return false ou true selon les cas
     */
    public boolean doActivity() {
        if (!sleep() && !eat(new Food(FoodType.BISCUIT))) {
            System.out.println(getName() + " pars faire son activité...");
            return true;
        }
        else {
            System.out.println(getName() + " est en train de dormir ou de manger.");
            return false;
        }
    }

    /**
     * Méthode qui change la magie des personnages
     * @param magic
     * @return int
     */
    public int changeMagic(int magic) {
        if (doActivity()) {
            System.out.println(getName() + " s'amuse et gagne de la magie de Noel");
            magic += 10;
        }
        else {
            System.out.println(getName() + " ne fait rien, sa magie descend.");
            magic -= 10;
        }
        return magic;
    }

    public void characterInfo() {
        StringBuilder result = new StringBuilder();
        result.append(" - ")
                    .append(this.getName())
                    .append(" (").append(this.getRace())
                    .append("), magie : ")
                    .append(this.getMagic())
                    .append(" | faim : ")
                    .append(this.getHungerMeter())
                    .append(" | Fatigué : ")
                    .append(this.isTirednessMeter() ? "Oui" : "Non")
                    .append("\n");
        System.out.print(result.toString());
    }

    /**
     * Méthode qui permet de faire déplacer un personnage
     * @param destination le batiment ou partir
     */
    public void move(SimulatorBuilding destination) {
        if (currentBuilding == null) {
            return;
        }

        if (destination == null || destination == currentBuilding) {
            return;
        }

        if (isTirednessMeter()) {
            return;
        }

        SimulatorBuilding startingBuilding = getCurrentBuilding();
        if (!destination.welcomeCharacter(this)) {
            return;
        }

        if (!(this instanceof Werewolf)) {
            System.out.println(getName() + " s'est deplace dans : " + destination.getClass().getName());
        }
        startingBuilding.removeCharacter(this);
    }

    /**
     * Méthode qui fait perdre de la nourriture tout les deux tours
     */
    public void losingFoodEveryTwoTurn(int turn, Confectionery confectionery) {
        if (turn % TURN_BEFORE_LOSING_FOOD != 0) {
            return;
        } else {
            setHungerMeter(Math.max(0, getHungerMeter() - 8));
            if (getHungerMeter() <= 10) {
                System.out.println(getName() + " est affamé, il court vers la nourriture !");
                if (confectionery != null && getCurrentBuilding() != confectionery && confectionery.canAccept(this)) {
                    this.move(confectionery);
                }
            }
        }
    }

    /**
     * Méthode qui fait manger le personnage au travers de stockRoom
     * @param stockRoom
     * @param type
     * @param quantity
     * @return
     */
    public boolean eatFromStock(StockRoom stockRoom, FoodType type, int quantity) {
        if (stockRoom == null || type == null || quantity <= 0) {
            return false;
        }

        int eatenCount = 0;
        for (int i = 0; i < quantity; i++) {
            if (getHungerMeter() >= 100) {
                break;
            }
            Food taken = stockRoom.takeFood(type);
            if (taken == null) {
                System.out.println("Plus de " + type.getName() + " en stock !");
                break;
            }
            if (!eat(taken)) {
                // Si le personnage ne peut finalement pas manger (ex: endormi ou hors Confectionery), on remet en stock
                stockRoom.addFood(taken);
                break;
            }
            eatenCount++;
        }
        return eatenCount > 0;
    }
}
