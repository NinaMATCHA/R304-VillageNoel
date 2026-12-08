import Building.SimulatorBuilding;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Humanoids.Humanoid;
import Characters.SimulatorCharacter;
import Building.Confectionery;

import java.util.ArrayList;
import java.util.List;

import static Utils.Generate.choose;
import static Utils.Generate.rd;

public class SantaClaussVillage {
    private SantaClaus santa;
    private double maxArea;
    private int maxCapacity;
    private SimulatorBuilding[] currentBuildings;
    private ArrayList<Colony> colonies;

    // TODO : Peut etre mettre un aleatoire pour faire des déplacements aleatoire
    private static final int TURN_BEFORE_CHARACTER_MOVE = 2;
    private static final int TURN_BEFORE_FUNERAL_ENCOUNTER = 8;

    public SantaClaussVillage(SantaClaus santa, double maxArea, int maxCapacity, SimulatorBuilding[] currentBuildings, ArrayList<Colony> colonies) {
        this.santa = santa;
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.currentBuildings = currentBuildings;
        this.colonies = colonies;
    }

    public SantaClaus getSanta() {
        return santa;
    }

    public void setSanta(SantaClaus santa) {
        this.santa = santa;
    }

    public double getMaxArea() {
        return maxArea;
    }

    public void setMaxArea(double maxArea) {
        this.maxArea = maxArea;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public SimulatorBuilding[] getCurrentBuildings() {
        return currentBuildings;
    }

    public void setCurrentBuildings(SimulatorBuilding[] currentBuildings) {
        this.currentBuildings = currentBuildings;
    }

    public ArrayList<Colony> getColonies() {
        return colonies;
    }

    public void setColonies(ArrayList<Colony> colonies) {
        this.colonies = colonies;
    }

    /**
     * Méthode qui compte le nombre de personnages
     * @return int
     */
    public int countPeople() {
        int total = 0;
        for (SimulatorBuilding building : currentBuildings) {
            total += building.getCurrentCapacity();
        }
        return total;
    }

    /**
     * Méthode qui affiche tout les personnages présent au village
     */
    public void showEveryone() {
        System.out.println("Personnages présent au village : " + countPeople());
    }

    /**
     * Méthode qui affiche tout les personnages dans tout les bâtiments
     */
    public void showEveryoneInAllBuildings() {
        for (SimulatorBuilding building : currentBuildings) {
            System.out.println(building.showActualCharactersInBuildingAndBuildingInfo());
        }
    }

    // TODO peut etre implementer ici ou dans le main le fait que les buildings se salissent à chaque tours et que les personnages perdent de la nourriture et se fatigue

    /**
     * Méthode qui fait déplacer les characters dans différents batiments
     * @param turn
     */
    public void moveCharacterInDifferentBuilding(int turn) {
        if (turn % TURN_BEFORE_CHARACTER_MOVE != 0) {
            return;
        }

        List<SimulatorCharacter> everyone = new ArrayList<>();

        for (SimulatorBuilding building : getCurrentBuildings()) {
            SimulatorCharacter[] characterPresent = building.getPresentCharacters();

            for (int i = 0 ; i < building.getCurrentCapacity(); i++) {
                everyone.add(characterPresent[i]);
            }
        }

        for (SimulatorCharacter character : everyone) {
            SimulatorBuilding destination = currentBuildings[rd(currentBuildings.length)];
            if (destination.canAccept(character)) {
                character.move(destination);
            }
        }
    }

    public void updateCharacterHungerMeter(int turn) {
        Confectionery confectionery = null;
        for (SimulatorBuilding building : currentBuildings) {
            if (building instanceof Confectionery c) {
                confectionery = c;
                break;
            }
        }

        List<SimulatorCharacter> everyone = new ArrayList<>();
        for (SimulatorBuilding building : getCurrentBuildings()) {
            SimulatorCharacter[] charactersPresent = building.getPresentCharacters();
            for (int i = 0; i < building.getCurrentCapacity(); i++) {
                everyone.add(charactersPresent[i]);
            }
        }

        for (SimulatorCharacter character : everyone) {
            character.losingFoodEveryTwoTurn(turn, confectionery);
        }
    }

    /**
     * Méthode qui s'occupe d'enclencher les rencontres funèbre
     * @param turn
     */
    public void funeralEncounterAllBuildings(int turn) {
        if (turn % TURN_BEFORE_FUNERAL_ENCOUNTER != 0 || currentBuildings == null) {
            return;
        }
        for (SimulatorBuilding building : currentBuildings) {
            if (building != null) {
                funeralEncounter(turn);
            }
        }
    }

    /**
     * Méthode qui s'occupe d'enclencher les rencontres funèbres dans un bâtiment.
     */
    public void funeralEncounter(int turn) {
        if (turn % TURN_BEFORE_FUNERAL_ENCOUNTER != 0) {
            return;
        }

        SimulatorBuilding chosenBuilding = choose(List.of(currentBuildings));
        SimulatorCharacter[] presents = chosenBuilding.getPresentCharacters();

        for (Colony colony : colonies) {

        }

        // Choisir une victime au hasard parmi les humanoïdes
        int target;
        do {
            target = rd(presents.length);
        } while (!(presents[target] instanceof Humanoid));

        // Les témoins humanoïdes perdent beaucoup de magie
        System.out.println(.getName() + " dévore " + presents[target].getName() + " !");
        building.removeCharacter(presents[target]);
        for (int i = 0; i < count; i++) {
            if (presents[i] instanceof Humanoid && !(presents[i] instanceof Werewolf) && presents[i] != victim) {
                presents[i].setMagic(Math.max(0, presents[i].getMagic() - 30));
            }
        }
    }
}