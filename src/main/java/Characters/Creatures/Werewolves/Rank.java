package Characters.Creatures.Werewolves;

/**
 * Rang d'un lycanthrope
 */
public enum Rank {
    ALPHA(1),
    BETA(2),
    GAMMA(3),
    OMEGA(4);

    private final int value;

    Rank(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
