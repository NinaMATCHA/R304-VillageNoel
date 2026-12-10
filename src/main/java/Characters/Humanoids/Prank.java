package Characters.Humanoids;

public enum Prank {
    MAGIC_MILK("Lait magique", 6),
    SOCK_SOUP("Soupe au bas", 5),
    ROLLED_TOILET_PAPER("Papier toilette roulé", 8),
    WIGGLY_EYES("Yeux remuants", 8),
    ZIPLINE("Tyrolienne", 5);

    private final String label;
    private final int power;

    Prank(String label, int power) {
        this.label = label;
        this.power = power;
    }

    public String getLabel() {
        return label;
    }

    public int getPower() {
        return power;
    }
}
