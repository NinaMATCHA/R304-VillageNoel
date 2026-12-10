import Building.SimulatorBuilding;
import Characters.Creatures.*;
import Characters.Creatures.Werewolves.*;
import Characters.Humanoids.ChildVisitor;
import Characters.Humanoids.Elf;
import Characters.Humanoids.Humanoid;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter;
import Building.Confectionery;

import java.util.ArrayList;
import java.util.List;

import static Utils.Generate.choose;
import static Utils.Generate.tryChance;
import static Utils.Generate.rd;
import Utils.TurnMessages;


public class SantaClaussVillage {
    private SantaClaus santa;
    private ArrayList<SimulatorCharacter> characters;
    private double maxArea;
    private int maxCapacity;
    private ArrayList<SimulatorBuilding> currentBuildings;
    private Colony colony;

    private static final int TURN_BEFORE_CHARACTER_MOVE = 2;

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
        return characters.size();
    }

    /**
     * Méthode qui affiche tout les personnages présent au village
     */
    public void showEveryone() {
        for (SimulatorCharacter character : characters) {
            character.characterInfo();
        }
    }

    /**
     * Méthode qui affiche tout les personnages dans tout les bâtiments
     */
    public void showEveryoneInAllBuildings() {
        for (SimulatorBuilding building : currentBuildings) {
            building.showActualCharactersInBuildingAndBuildingInfo();
        }
    }

    /**
     * Méthode qui fait baisser la propreté des bâtiments
     */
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

        for (SimulatorCharacter character : characters) {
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

        for (Pack pack : colony.getPacks()) {
            SimulatorBuilding destination = currentBuildings.get(rd(currentBuildings.size()));
            if (destination.canAccept(pack.getCouple().getMale())) {
                pack.movePack(destination);
            }
        }
    }

    /**
     * Méthode qui met à jour la barre de faim des personnages
     * @param turn
     */
    public void updateCharacterHungerMeter(int turn) {
        Confectionery confectionery = null;
        for (SimulatorBuilding building : currentBuildings) {
            if (building instanceof Confectionery c) {
                confectionery = c;
                break;
            }
        }
        choose(characters).losingFoodEveryTwoTurn(turn, confectionery);
    }

    /**
     * Méthode qui verifie si les bonhommes de neige fondent.
     */
    public void checkForMeltingSnowmen() {
        this.getCharacters().forEach(character -> {
            if (character instanceof Snowman snowman) {
                snowman.killSnowman(snowman.getCurrentBuilding());
            }
        });
    }

    /**
     * Méthode qui s'occupe d'enclencher les rencontres funèbres dans un bâtiment.
     */
    public void funeralEncounter() {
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
        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, werewolf.getName() + " dévore " + humanoids.get(target).getName() + " !");
        this.removeCharacter(humanoids.get(target));
        chosenBuilding.removeCharacter(humanoids.get(target));
        for (SimulatorCharacter witness : humanoids) {
            if (witness instanceof Humanoid) {
                witness.setMagic(Math.max(0, witness.getMagic() - 30));
            }
        }
    }

    /**
     * Méthode qui met à jour les farces des lutins
     */
    public void updatePranks() {
        for (SimulatorCharacter character : characters) {
            if (character instanceof Lutin lutin) {
                lutin.updateTransformation();
                lutin.doPrank(lutin.getCurrentBuilding());
            }
        }
    }

    public void makeCharacterDoNoise() {
        for (SimulatorCharacter character : characters) {
            if (rd(100) < 5) {
                character.doNoise();
            }
        }
    }
}