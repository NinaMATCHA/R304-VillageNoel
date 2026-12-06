package Characters.Creatures.Werewolves;
import Characters.Creatures.Creature;

public class Werewolf extends Creature {

    // ENUMS
    public enum Rank {
        ALPHA(1),
        BETA(2),
        GAMMA(3),
        OMEGA(4);

        Rank(int i) {
        }
    }

    public enum AgeCat {
        YOUNG(1.0),
        ADULT(2.0),
        OLD(0.5);

        AgeCat(double i) {
        }
    }

    // ATTRIBUTS
    private Rank rank;
    private AgeCat ageCat;
    private int strength;
    private int dominationFactor;
    private int level;
    private int impetuosityFactor;
    private Pack pack;

    /**
     * Constructeur de la classe Werewolf
     * 
     * @param name
     * @param gender
     * @param race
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
        int magic, AgeCat ageCat, int strength, int dominationFactor, Rank rank, int impetuosityFactor, Pack pack) {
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
        this.level = this.strength + this.dominationFactor + this.rank.ordinal();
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

    public void howl(Howl howl) {
        System.out.println("AAAAAAAAAAOU");
    }

    public void listenHowling(Howl howl) {
        System.out.println("J'entends un hurlement au loin... *img depressive de loup random*");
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
