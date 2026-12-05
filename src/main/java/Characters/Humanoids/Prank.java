package Characters.Humanoids;

public enum Prank {
    MAGIC_MILK("Lait magique", 5),
    SOCK_SOUP("Soupe au bas", 3),
    ROLLED_TOILET_PAPER("Papier toilette roulé", 5),
    WIGGLY_EYES("Yeux remuants", 7),
    ZIPLINE("Tyrolienne", 6);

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
