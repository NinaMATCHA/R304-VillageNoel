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
import static Utils.Generate.tryChance;
import static Utils.Generate.rd;

public class SantaClaussVillage {
    private SantaClaus santa;
    private ArrayList<SimulatorCharacter> characters;
    private double maxArea;
    private int maxCapacity;
    private ArrayList<SimulatorBuilding> currentBuildings;
    private Colony colony;

    private static final int TURN_BEFORE_CHARACTER_MOVE = 2;
    private static final int TURN_BEFORE_FUNERAL_ENCOUNTER = 8;

    public SantaClaussVillage(SantaClaus santa, ArrayList<SimulatorCharacter> characters, double maxArea, int maxCapacity, ArrayList<SimulatorBuilding> currentBuildings, Colony colony) {
        this.santa = santa;
        this.characters = characters;
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.currentBuildings = currentBuildings;
        this.colony = colony;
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

    public ArrayList<SimulatorBuilding> getCurrentBuildings() {
        return currentBuildings;
    }

    public void setCurrentBuildings(ArrayList<SimulatorBuilding> currentBuildings) {
        this.currentBuildings = currentBuildings;
    }

    public ArrayList<SimulatorCharacter> getCharacters() {
        return characters;
    }

    public void setCharacters(ArrayList<SimulatorCharacter> characters) {
        this.characters = characters;
    }

    public void addCharacter(SimulatorCharacter character) {
        this.characters.add(character);
    }

    public void removeCharacter(SimulatorCharacter character) {
        this.characters.remove(character);
    }

    public void setColony(Colony colony) {
        this.colony = colony;
    }

    public Colony getColony() {
        return colony;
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

    // TODO les personnages perdent de la nourriture et se fatigue

    public void buildingCleanlinessDecrease() {
        int i = 0;
        while (tryChance(100,20,i)) {
            SimulatorBuilding building = choose(currentBuildings);
            building.decreaseCleanliness();
            i++;
        }
    }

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
            List<SimulatorBuilding> destinations = new ArrayList<>();
            for (SimulatorBuilding building : currentBuildings) {
                if (building != character.getCurrentBuilding()
                        && building.getCurrentCapacity() < building.getMaxCapacity()
                        && building.canAccept(character)) {
                    destinations.add(building);
                }
            }

            if (!destinations.isEmpty()) {
                SimulatorBuilding destination = destinations.get(rd(destinations.size()));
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

        for (SimulatorCharacter character : characters) {
            character.losingFoodEveryTwoTurn(turn, confectionery);
        }
    }

    /**
     * Méthode qui s'occupe d'enclencher les rencontres funèbres dans un bâtiment.
     */
    public void funeralEncounter(int turn) {
        if (turn % TURN_BEFORE_FUNERAL_ENCOUNTER != 0) {
            return;
        }

        if (colony.getAllWerewolves().isEmpty()) {
            return;
        }

        SimulatorBuilding chosenBuilding = choose(currentBuildings);
        ArrayList<SimulatorCharacter> humanoids = new ArrayList<>();
        for (SimulatorCharacter character : chosenBuilding.getPresentCharacters()) {
            if (character instanceof Humanoid) {
                humanoids.add(character);
            }
        }
        if (humanoids.isEmpty()) {
            return;
        }
        Werewolf werewolf = choose(colony.getAllWerewolves());

        // Choisir une victime au hasard parmi les humanoïdes
        int target = rd(humanoids.size());
        // Les témoins humanoïdes perdent beaucoup de magie
        System.out.println(werewolf.getName() + " dévore " + humanoids.get(target).getName() + " !");
        this.removeCharacter(humanoids.get(target));
        chosenBuilding.removeCharacter(humanoids.get(target));
        for (SimulatorCharacter witness : humanoids) {
            if (witness instanceof Humanoid) {
                witness.setMagic(Math.max(0, witness.getMagic() - 30));
            }
        }
    }
}