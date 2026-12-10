public enum Difficulty {
    EASY("Facile", 4, 2000),
    NORMAL("Normale", 3, 3000),
    HARD("Difficile", 2, 5000);

    private final String label;
    private final int actionsPerTurn;
    private final int victoryMagic;

    Difficulty(String label, int actionsPerTurn, int victoryMagic) {
        this.label = label;
        this.actionsPerTurn = actionsPerTurn;
        this.victoryMagic = victoryMagic;
    }

    public String getLabel() {
        return label;
    }

    public int getActionsPerTurn() {
        return actionsPerTurn;
    }

    public int getVictoryMagic() {
        return victoryMagic;
    }
}
