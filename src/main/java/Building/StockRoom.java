package Building;

import Characters.SimulatorCharacter;
import Food.Food;
import Food.FoodType;
import java.util.ArrayList;
import java.util.List;

public class StockRoom extends SimulatorBuilding {

    private List<Food> stock = new ArrayList<>();

    public StockRoom(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    public List<Food> getStock() {
        return stock;
    }

    /**
     * Méthode qui verifie si un personnage peut etre accepté dans le batiment
     * @param character
     * @return false
     */
    @Override
    public boolean canAccept(SimulatorCharacter character) {
        return false;
    }

    /**
     * Méthode qui ajoute de la nourriture
     * @param food
     */
    public void addFood(Food food) {
        if (food != null) {
            stock.add(food);
        }
    }

    /**
     * Méthode qui ajout la nourriture selon la quantité
     * @param type
     * @param quantity
     */
    public void addFood(FoodType type, int quantity) {
        if (type == null || quantity <= 0) {
            return;
        }
        for (int i = 0; i < quantity; i++) {
            stock.add(new Food(type));
        }
    }

    /**
     * Méthode qui enlève de la nourriture
     * @param food
     */
    public void removeFood(Food food) {
        stock.remove(food);
    }

    public int countFood(FoodType type) {
        if (type == null) {
            return 0;
        }
        int count = 0;
        for (Food f : stock) {
            if (f != null && type.getName().equals(f.getName())) {
                count++;
            }
        }
        return count;
    }

    public boolean hasFood(FoodType type) {
        return countFood(type) > 0;
    }

    /**
     * Retire et retourne une portion correspondant au FoodType demandé,
     * ou null si le stock n'en contient pas.
     */
    public Food takeFood(FoodType type) {
        if (type == null) {
            return null;
        }
        for (int i = 0; i < stock.size(); i++) {
            Food f = stock.get(i);
            if (f != null && type.getName().equals(f.getName())) {
                return stock.remove(i);
            }
        }
        return null;
    }

    /**
     * Méthode qui fait retirer la nourriture par rapport a la quantité
     * @param type
     * @param quantity
     * @return taken
     */
    public List<Food> takeFood(FoodType type, int quantity) {
        List<Food> taken = new ArrayList<>();
        if (type == null || quantity <= 0) {
            return taken;
        }
        for (int i = 0; i < quantity; i++) {
            Food food = takeFood(type);
            if (food == null) {
                break; // Plus assez de stock
            }
            taken.add(food);
        }
        return taken;
    }

    /**
     * Méthode qui affiche la nourriture actuelle en stock
     */
    public void showFood() {
        for (int i = 0; i < stock.size(); i++) {
            Food f = stock.get(i);
            System.out.println((i + 1) + ". " + f.getName() + " = " + f.getValue());
        }
    }
}