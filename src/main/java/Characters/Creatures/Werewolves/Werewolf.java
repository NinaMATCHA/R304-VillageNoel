package Characters.Creatures.Werewolves;
import Characters.Creatures.Creature;

public class Werewolf extends Creature {

    // ATTRIBUTS
    private Rank rank;
    private AgeCat ageCat;
    private int strength;
    private int dominationFactor;
    private int level;
    private double impetuosityFactor;
    private Pack pack;

    /**
     * Constructeur de la classe Werewolf
     * 
     * @param name
     * @param gender
     * @param age
     * @param hungerMeter
     * @param tirednessMeter
     * @param magic
     * @param ageCat
     * @param strength
     * @param dominationFactor
     * @param rank
     * @param impetuosityFactor
     * @param pack
     */
    public Werewolf(String name, Gender gender, int age, int hungerMeter, boolean tirednessMeter,
        int magic, AgeCat ageCat, int strength, int dominationFactor, Rank rank, double impetuosityFactor, Pack pack) {
        super(name, gender, age, hungerMeter, tirednessMeter, magic);
        super.setRace("Werewolf");
        this.ageCat = ageCat;
        this.strength = strength;
        this.dominationFactor = dominationFactor;
        this.rank = rank;
        this.impetuosityFactor = impetuosityFactor;
        this.pack = pack;
        this.calculateLevel();
    }

    private void calculateLevel() {
        int rankValue = (this.rank != null) ? this.rank.getValue() : 0;
        this.level = this.strength + this.dominationFactor + rankValue;
    }

    public AgeCat getAgeCat() {
        return this.ageCat;
    }

    public Rank getRank() {
        return this.rank;
    }

    public int getLevel() {
        return this.level;
    }

    public int getStrength() {
        return this.strength;
    }

    public Pack getPack() {
        return this.pack;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
        calculateLevel();
    }

    public void setPack(Pack pack) {
        this.pack = pack;
    }

    public void setStrength(int strength) {
        this.strength = strength;
        calculateLevel();
    }

    public void setAgeCat(AgeCat ageCat) {
        this.ageCat = ageCat;
    }

    public void setDominationFactor(int dominationFactor) {
        this.dominationFactor = dominationFactor;
        calculateLevel();
    }

    public int getDominationFactor() {
        return this.dominationFactor;
    }

    @Override
    public String toString() {
        return "Werewolf{"
                + ", strength=" + this.strength
                + ", dominationFactor=" + this.dominationFactor
                + ", rank=" + this.rank
                + ", level=" + this.level
                + ", impetuosityFactor=" + this.impetuosityFactor
                + '}';
    }

    public void howl(Howl.HowlType type) {
        Howl howl = new Howl(this, type);
        System.out.println(this.getName() + " hurle : AOUUUUU ! (" + type + ") ");

        if (this.pack != null) {
            this.pack.broadcastHowl(howl);
        }
    }

    public void hearHowl(Howl howl) {
        if (howl == null || howl.getHowler() == this) {
            return;
        }

    }

    /**
     * Tente de dominer un autre loup-garou
     * @param other L'autre loup-garou
     * @return true si la domination est réussie, false sinon
     */
    public boolean domination(Werewolf other) {
        if (other.getRank() == Rank.ALPHA && other.getGender().equals(Gender.F)) {
            System.out.println("Impossible : c'est la femelle alpha !");
            return false;
        } else if (impetuosityFactor * strength <= other.getStrength()) {
            System.out.println("Impossible : l'adversaire semble trop fort...");
            return false;
        } else if (other.getRank() == Rank.OMEGA || other.getLevel() < this.getLevel()) {
            System.out.println("Domination");
            this.dominationFactor += 1;
            other.dominationFactor += -1;
            if (this.getRank().ordinal() > other.getRank().ordinal()) {
                Rank tmp = this.getRank();
                this.setRank(other.getRank());
                other.setRank(tmp);
                System.out.println("Rang echange : " + this.getRank());
                calculateLevel();
                System.out.println("level : " + this.getLevel());
                return true;
            }
        }
        return false;
    }

    public void loneWolf() {
        this.pack.removeMember(this);
        this.pack.getColony().addLoneWerewolf(this);
        this.pack = null;
        this.rank = null;
        System.out.println(this.getName() + " est maintenant un loup-garou solitaire.");
    }


    public void transform() {
        // TODO : Transformer reellement le loup-garou en humain et vice versa
        if (this.getRace().equals("Werewolf")) {
            this.setRace("Human");
        } else {
            this.setRace("Werewolf");
        }
        System.out.println(this.getName() + " se transforme en " + this.getRace() + "!");

    }
}
