package Characters;

import Building.*;
import Building.Cabins.Cabin;
import Characters.Creatures.Werewolves.Werewolf;
import Food.Food;
import Food.FoodType;

import java.util.ArrayList;
import java.util.List;

import static Utils.Generate.choose;
import static Utils.Generate.rd;
import Utils.TurnMessages;


/**
 * Class mère SimulatorCharacter qui recupère toutes les informations des characters
 * et leur fait faire des actions différentes
 *
 * @author Ewan FRANCOIS
 * @version 1.1
 */
public abstract class SimulatorCharacter {

    private static final int TURN_BEFORE_GETTING_TIRED = 2;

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
    private int tirednessMeter = 100;
    private int magic;

    private SimulatorBuilding currentBuilding;

    public static final List<FoodType> foodTypes = new ArrayList<>(
            List.of(
                    FoodType.BISCUIT,
                    FoodType.CHOCOLAT_CHAUD,
                    FoodType.GUIMAUVE,
                    FoodType.GRUAU_AVOINE,
                    FoodType.FRIANDISE
            )
    );

    private static final int TURN_BEFORE_LOSING_FOOD = 2;
    private static final int TURN_BEFORE_GAINING_TIREDNESS = 2;

    // --- CONSTRUCTEURS ---
    public SimulatorCharacter() {
        this.name = "";
        this.gender = null;
        this.race = "";
        this.age = 0;
        this.magic = 0;
    }

    public SimulatorCharacter(String name, Gender gender, int age, int hungerMeter, int tirednessMeter, int magic) {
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

    public int getTirednessMeter() {
        return tirednessMeter;
    }

    public void setTirednessMeter(int tirednessMeter) {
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
     */
    public void doNoise() {
        TurnMessages.add(TurnMessages.Category.PERSONNAGES,
                "Coucou, je suis " + getRace() + ", je m'appelle " + getName() + " et j'ai " + getAge() + " ans.");
    }

    /**
     * Méthode qui fait faire manger les personnages
     * @param food
     * @return true ou false selon les cas
     */
    public boolean eat(Food food) {
        if (sleep()) {
            TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " est entrain de dormir...");
            return false;
        }
        if (!(getCurrentBuilding() instanceof Confectionery)) {
            return false;
        }
        if (food == null) {
            TurnMessages.add(TurnMessages.Category.NOURRITURE, getName() + " n'a rien à manger.");
            return false;
        }

        int hungerGain = food.getValue();
        setHungerMeter(Math.min(100, getHungerMeter() + hungerGain));
        TurnMessages.add(TurnMessages.Category.NOURRITURE, getName() + " mange " + food.getName() + " (faim : " + getHungerMeter() + ").");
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
        if (getTirednessMeter() == 0 ) {
            TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " s'endort...");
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
        if (!sleep() && !eat(new Food(choose(foodTypes)))) {
            TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " pars faire son activité...");
            return true;
        }
        else {
            TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " est en train de dormir ou de manger.");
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
            TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " s'amuse et gagne de la magie de Noel");
            magic += 10;
        }
        else {
            TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " ne fait rien, sa magie descend.");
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
                    .append(this.getTirednessMeter())
                    .append("\n");
        System.out.print(result.toString());
    }

    /**
     * Méthode qui permet de faire déplacer un personnage
     * @param destination le batiment ou partir
     */
    public void move(SimulatorBuilding destination) {
        if (destination == null || destination == currentBuilding) {
            return;
        }

        if (getTirednessMeter() == 0) {
            return;
        }

        SimulatorBuilding startingBuilding = getCurrentBuilding();
        if (!destination.welcomeCharacter(this)) {
            return;
        }

        String nom = destination.getClass().getSimpleName();
        if (!(this instanceof Werewolf)) {
            TurnMessages.add(TurnMessages.Category.DEPLACEMENTS, getName() + " s'est deplace dans : " + nom);

            if (destination instanceof Playground) {
                TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " va jouer dans le terrain de jeu !");
                ((Playground) destination).doActivity();
            } else if (destination instanceof Shop) {
                TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " va faire du shopping !");
                ((Shop) destination).doActivity();
            } else if (destination instanceof School) {
                TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " va a l'ecole !");
                ((School) destination).doActivity();
            } else if (destination instanceof Office) {
                TurnMessages.add(TurnMessages.Category.ACTIVITES, getName() + " va travailler !");
                ((Office) destination).workEveryone();
            }

        }
        if (startingBuilding != null) {
            startingBuilding.removeCharacter(this);
        }
    }

    /**
     * Méthode qui fait perdre de la nourriture tout les deux tours
     */
    public void losingFoodEveryTwoTurn(int turn, Confectionery confectionery) {
        if (turn % TURN_BEFORE_LOSING_FOOD != 0) {
            return;
        } else {
            setHungerMeter(Math.max(0, getHungerMeter() - rd(70)));
            if (getHungerMeter() <= 10) {
                TurnMessages.add(TurnMessages.Category.NOURRITURE, getName() + " est affamé et cherche la confiserie.");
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
                TurnMessages.add(TurnMessages.Category.NOURRITURE, "Plus de " + type.getName() + " en stock !");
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

    /**
     * Méthode qui fait augmenter le sommeil tout les deux tours
     */
    public void gettingTiredEveryTwoTurns(int turn, Cabin maleCabin, Cabin femaleCabin) {
        if (turn % TURN_BEFORE_GETTING_TIRED != 0) {
            return;
        } else {
            setTirednessMeter(Math.max(0, getTirednessMeter() - rd(70)));;
            if (getTirednessMeter() == 0) {
                TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " est épuisé et va dormir.");
                setMagic(Math.max(0, getMagic() - 20));
                if (getGender() == Gender.M) {
                    TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " va dormir dans la cabane des hommes.");
                    this.move(maleCabin);
                } else if (getGender() == Gender.F) {
                    TurnMessages.add(TurnMessages.Category.PERSONNAGES, getName() + " va dormir dans la cabane des femmes.");
                    this.move(femaleCabin);
                }
            }
        }
    }

}
