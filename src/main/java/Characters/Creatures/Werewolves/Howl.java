package Characters.Creatures.Werewolves;

/**
 * Représente un hurlement d'un lycanthrope.
 */
public class Howl {
    private final Werewolf howler;
    private final boolean response;

    public enum HowlType {
        PACK,

        DOMINANT,
        SUBMISSIVE,
        AGGRESSIVE,
    }
    HowlType type;

    /**
     * Constructeur de la classe Howl
     * 
     * @param howler Le lycanthrope qui hurle
     * @param type   Le type de hurlement
     */
    public Howl(Werewolf howler, HowlType type) {
        this(howler, type, false);
    }

    public Howl(Werewolf howler, HowlType type, boolean response) {
        this.howler = howler;
        this.type = type;
        this.response = response;
    }

    public Werewolf getHowler() {
        return howler;
    }

    public HowlType getType() {
        return type;
    }

    public boolean isResponse() {
        return response;
    }

    public String toString() {
        return "Hurlement de " + howler.getName() + " de type " + type;
    }
}