package Utils;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class TurnMessages {
    public enum Category {
        DEPLACEMENTS("DEPLACEMENT"),
        LOUPS_GAROUS("LOUPS-GAROUS"),
        PERSONNAGES("PERSONNAGES"),
        BATIMENTS("BATIMENTS"),
        ACTIVITES("ACTIVITES"),
        NOURRITURE("NOURRITURE"),
        FARCES("FARCES");

        private final String label;

        Category(String label) {
            this.label = label;
        }
    }

    private static final Map<Category, List<String>> messages = new EnumMap<>(Category.class);
    private static boolean collecting;

    private TurnMessages() {
    }

    /**
     * Methode qui initialise le tour en cours, en effaçant les messages précédents et en activant la collecte des messages.
     */
    public static void beginTurn() {
        messages.clear();
        collecting = true;
    }

    /**
     * Methode qui ajoute un message à la catégorie correspondante. Si la collecte est activée, le message est stocké pour affichage ultérieur. Sinon, il est affiché immédiatement.
     * @param category
     * @param message
     */
    public static void add(Category category, String message) {
        if (collecting) {
            messages.computeIfAbsent(category, key -> new ArrayList<>()).add(message);
            return;
        }

        System.out.println("=== " + category.label + " ===");
        System.out.println(message);
    }

    /**
     * Methode qui affiche tous les messages collectés pour chaque catégorie, puis désactive la collecte.
     */
    public static void displayTurn() {
        collecting = false;
        for (Category category : Category.values()) {
            List<String> categoryMessages = messages.get(category);
            if (categoryMessages == null || categoryMessages.isEmpty()) {
                continue;
            }

            System.out.println("\n=== " + category.label + " ===");
            for (String message : categoryMessages) {
                System.out.println(message);
            }
        }
        messages.clear();
    }
}
