package Characters;

import Food.Food;
import Food.FoodType;

/**
 * Class mère SimulatorCharacter qui recupère toutes les informations des characters
 * et leur fait faire des actions différentes
 *
 * @author Ewan FRANCOIS
 * @version 1.1
 */

public class SimulatorCharacter {

    // --- VARIABLES ---

    private String name;
    private String sexe;
    private String race;
    private int age;
    private int hungerMeter;
    private boolean tirednessMeter;
    private int magic;

    // --- CONSTRUCTEURS ---

    public SimulatorCharacter() {
        this.name = "";
        this.sexe = "";
        this.race = "";
        this.age = 0;
        this.hungerMeter = 0;
        this.tirednessMeter = false;
        this.magic = 0;
    }

    public SimulatorCharacter(String name, String sexe, String race, int age, int hungerMeter, boolean tirednessMeter, int magic) {
        this.name = name;
        this.sexe = sexe;
        this.race = race;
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

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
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

    // --- METHODES ---

    /**
     * Méthode qui fait les bruits des créatures
     * @param race
     */
    public void doNoice(String race) {
        System.out.println("Coucou, je suis " + getRace() + ", je m'appelle " + getName() + " et j'ai " + getAge());
    }

    /**
     * Méthode qui fait déplacer les personnages
     */
    public void move() {
        // TODO : Se deplace dans les divers batiments
    }

    /**
     * Méthode qui fait faire manger les personnages
     * @param food
     * @return true ou false selon les cas
     */
    public boolean eat(Food food) {
        if (sleep()) {
            System.out.println(getName() + " mange...");
            return true;
        }
        else {
            System.out.println(getName() + " est entrain de dormir, il ne peut manger.");
            return false;
        }
    }

    /**
     * Méthode qui fait faire dormir les personnages
     * @return false ou true selon les cas
     */
    public boolean sleep() {
        if (isTirednessMeter()) {
            System.out.println(getName() + " s'endort...");
            return false;
        }
        else {
            return true;
        }
    }

    /**
     * Méthode qui fait faire les activités aux personnages
     * @return false ou true selon les cas
     */
    public boolean doActivity() {
        if (sleep() || !eat(new Food(FoodType.BISCUIT))) {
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
            System.out.println(getName() + " ne s'amuse pas et perd de la magie de Noel");
            magic -= 10;
        }
        return magic;
    }
}
