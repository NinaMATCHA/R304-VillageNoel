import Building.Cleanliness;
import Building.Confectionery;
import Building.Cabins.MaleCabin;
import Building.StockRoom;
import Characters.Humanoids.Lutin;
import Characters.SimulatorCharacter.Gender;
import Food.Food;
import Food.FoodType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe StockRoom et la consommation de nourriture via eatFromStock().
 */
public class StockRoomTest {

    private StockRoom stockRoom;
    private Confectionery confectionery;
    private MaleCabin maleCabin;
    private Lutin lutin;

    @BeforeEach
    void setUp() {
        stockRoom = new StockRoom(30.0, 50, Cleanliness.BON);
        stockRoom.getStock().clear(); // On repart d'un stock vide pour isoler chaque test

        confectionery = new Confectionery(50.0, 5, Cleanliness.BON);
        maleCabin = new MaleCabin(40.0, 5, Cleanliness.CORRECT);

        lutin = new Lutin("Pipo", Gender.M, 120, 100, 100, 10, 0);
        maleCabin.welcomeCharacter(lutin);
    }

    @Test
    void testStockRoomNaccepteAucunPersonnage() {
        assertFalse(stockRoom.canAccept(lutin), "StockRoom ne doit accepter aucun personnage.");
        assertFalse(stockRoom.canAccept(null), "StockRoom doit refuser null.");
    }

    @Test
    void testAddFoodEtCountFood() {
        stockRoom.addFood(new Food(FoodType.BISCUIT));
        stockRoom.addFood(FoodType.BISCUIT, 3);
        stockRoom.addFood(FoodType.GUIMAUVE, 2);

        assertEquals(4, stockRoom.getStock().get(FoodType.BISCUIT));
        assertEquals(2, stockRoom.getStock().get(FoodType.GUIMAUVE));
        assertEquals(4, stockRoom.countFood(FoodType.BISCUIT), "Il doit y avoir 4 biscuits en stock.");
        assertEquals(2, stockRoom.countFood(FoodType.GUIMAUVE), "Il doit y avoir 2 guimauves en stock.");
        assertEquals(0, stockRoom.countFood(FoodType.CHOCOLAT_CHAUD), "Il ne doit pas y avoir de chocolat chaud.");
        assertTrue(stockRoom.hasFood(FoodType.BISCUIT));
        assertFalse(stockRoom.hasFood(FoodType.CHOCOLAT_CHAUD));
    }

    @Test
    void testShowFoodAfficheLesQuantites() {
        stockRoom.addFood(FoodType.BISCUIT, 3);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            stockRoom.showFood();
        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("biscuit x3"));
    }

    @Test
    void testAddFoodIgnoreValeursInvalides() {
        stockRoom.addFood((Food) null);
        stockRoom.addFood(null, 3);
        stockRoom.addFood(FoodType.BISCUIT, 0);
        stockRoom.addFood(FoodType.BISCUIT, -2);

        assertTrue(stockRoom.getStock().isEmpty(), "Les entrées invalides ou nulles ne doivent rien ajouter.");
        assertEquals(0, stockRoom.countFood(FoodType.BISCUIT));
    }

    @Test
    void testTakeFoodUnitaireEtMultiple() {
        stockRoom.addFood(FoodType.GRUAU_AVOINE, 2);
        stockRoom.addFood(FoodType.BISCUIT, 1);

        Food takenOne = stockRoom.takeFood(FoodType.GRUAU_AVOINE);
        assertNotNull(takenOne);
        assertEquals("gruau d'avoine", takenOne.getName());
        assertEquals(20, takenOne.getValue());
        assertEquals(1, stockRoom.countFood(FoodType.GRUAU_AVOINE));

        // Demande de 3 portions alors qu'il n'en reste qu'1 : doit en retourner 1 sans planter
        List<Food> takenBatch = stockRoom.takeFood(FoodType.GRUAU_AVOINE, 3);
        assertEquals(1, takenBatch.size());
        assertEquals(0, stockRoom.countFood(FoodType.GRUAU_AVOINE));

        // Stock épuisé : doit renvoyer null
        assertNull(stockRoom.takeFood(FoodType.GRUAU_AVOINE));
    }

    @Test
    void testRemoveFood() {
        Food biscuit = new Food(FoodType.BISCUIT);
        stockRoom.addFood(biscuit);
        assertEquals(1, stockRoom.countFood(FoodType.BISCUIT));

        stockRoom.removeFood(biscuit);
        assertEquals(0, stockRoom.countFood(FoodType.BISCUIT));
    }

    @Test
    void testEatFromStockPrendPlusieursPortionsEtPlafonneA100() {
        lutin.move(confectionery);
        lutin.setHungerMeter(75);
        stockRoom.addFood(FoodType.BISCUIT, 5); // +10 chacun -> 75 -> 85 -> 95 -> 100 (3 biscuits max)

        boolean ate = lutin.eatFromStock(stockRoom, FoodType.BISCUIT, 5);

        assertTrue(ate, "Le lutin doit avoir mangé depuis le stock.");
        assertEquals(100, lutin.getHungerMeter(), "La faim doit être plafonnée à 100.");
        assertEquals(2, stockRoom.countFood(FoodType.BISCUIT), "Seuls 3 biscuits doivent avoir été consommés.");
    }

    @Test
    void testEatFromStockSArreteSiStockInsuffisant() {
        lutin.move(confectionery);
        lutin.setHungerMeter(20);
        stockRoom.addFood(FoodType.BISCUIT, 2); // +20 au total -> 40

        boolean ate = lutin.eatFromStock(stockRoom, FoodType.BISCUIT, 4);

        assertTrue(ate, "Le lutin doit manger les 2 biscuits disponibles.");
        assertEquals(40, lutin.getHungerMeter());
        assertEquals(0, stockRoom.countFood(FoodType.BISCUIT), "Le stock de biscuits doit être vide.");
    }

    @Test
    void testEatFromStockRenvoieFalseSiStockVide() {
        lutin.move(confectionery);
        lutin.setHungerMeter(50);

        boolean ate = lutin.eatFromStock(stockRoom, FoodType.BISCUIT, 2);

        assertFalse(ate, "Sans stock disponible, eatFromStock doit renvoyer false.");
        assertEquals(50, lutin.getHungerMeter());
    }
}