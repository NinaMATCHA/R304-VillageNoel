package Building;

import Characters.SimulatorCharacter;
import Food.Food;
import Food.FoodType;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class StockRoom extends SimulatorBuilding {

    private final Map<FoodType, Integer> stock = new EnumMap<>(FoodType.class);

    public StockRoom(double area, int maxCapacity, Cleanliness cleanliness) {
        super(area, maxCapacity, cleanliness);
    }

    /**
     * Retourne le stock regroupé par type de nourriture et quantité.
     */
    public Map<FoodType, Integer> getStock() {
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
        if (food == null) {
            return;
        }

        FoodType type = findFoodType(food);
        if (type == null) {
            throw new IllegalArgumentException("Type de nourriture inconnu : " + food.getName());
        }
        addFood(type, 1);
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
        // Integer qui permet d'ajouter la quantite
        stock.merge(type, quantity, Integer::sum);
    }

    /**
     * Méthode qui enlève de la nourriture
     * @param food
     */
    public void removeFood(Food food) {
        if (food == null) {
            return;
        }

        FoodType type = findFoodType(food);
        if (type != null) {
            removeFood(type, 1);
        }
    }

    private void removeFood(FoodType type, int quantity) {
        int remaining = stock.getOrDefault(type, 0) - quantity;
        if (remaining > 0) {
            stock.put(type, remaining);
        } else {
            stock.remove(type);
        }
    }

    private FoodType findFoodType(Food food) {
        for (FoodType type : FoodType.values()) {
            if (type.getName().equals(food.getName())) {
                return type;
            }
        }
        return null;
    }

    public int countFood(FoodType type) {
        return type == null ? 0 : stock.getOrDefault(type, 0);
    }

    public boolean hasFood(FoodType type) {
        return countFood(type) > 0;
    }

    /**
     * Retire et retourne une portion correspondant au FoodType demandé,
     * ou null si le stock n'en contient pas.
     */
    public Food takeFood(FoodType type) {
        if (!hasFood(type)) {
            return null;
        }
        removeFood(type, 1);
        return new Food(type);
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
        // Iterator qui permet de parcourir
        Iterator<Map.Entry<FoodType, Integer>> iterator = stock.entrySet().iterator();
        int i = 1;
        while (iterator.hasNext()) {
            Map.Entry<FoodType, Integer> entry = iterator.next();
            FoodType type = entry.getKey();
            System.out.println(i++ + ". " + type.getName()
                    + " x" + entry.getValue() + " = " + type.getValue() + " par portion");
        }
    }
}