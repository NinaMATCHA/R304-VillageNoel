import Building.SimulatorBuilding;
import Characters.Creatures.Werewolves.Colony;
import java.util.ArrayList;

public class SantaClaussVillage {
    private SantaClaus santa;
    private double maxArea;
    private int maxCapacity;
    private SimulatorBuilding[] currentBuildings;
    private ArrayList<Colony> colonies;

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

    //TODO : Genere des evenements dans le village (affamer fatiguer batiment a salir etc...)
}