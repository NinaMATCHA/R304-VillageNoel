package Characters.Creatures.Werewolves;

/**
 * Représente un hurlement d'un lycanthrope.
 */
public class Howl {
    private final Werewolf howler;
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
        this.howler = howler;
        this.type = type;
    }

    public Werewolf getHowler() {
        return howler;
    }

    public String toString() {
        return "Hurlement de " + howler.getName() + " de type " + type;
    }
}