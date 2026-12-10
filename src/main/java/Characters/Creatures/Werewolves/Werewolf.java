package Characters.Creatures.Werewolves;
import Characters.Creatures.Creature;
import Utils.TurnMessages;


import static Utils.Generate.rd;

/**
 * Représente un lycanthrope.
 *
 * @author MATIC CHARBIT Nina
 *
 * @version 1.0
 */
public class Werewolf extends Creature {
    private Rank rank;
    private AgeCat ageCat;
    private int strength;
    private int dominationFactor;
    private int level;
    private double impetuosityFactor;
    private Pack pack;
    private Colony colony;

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
    public Werewolf(String name, Gender gender, int age, int hungerMeter, int tirednessMeter,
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

    /**
     * Calcule le niveau du lycanthrope en fonction de sa force, de son facteur de domination et de son rang
     */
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

    public Colony getColony() {
        return colony;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
        calculateLevel();
    }

    public void setPack(Pack pack) {
        this.pack = pack;
    }

    public void setColony(Colony colony) {
        this.colony = colony;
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
        return "\n" + this.getName() + " : " +
                "strength : " + this.strength
                + " | dominationFactor : " + this.dominationFactor
                + " | rank : " + this.rank
                + " | level : " + this.level
                + " | impetuosityFactor : " + this.impetuosityFactor;
    }

    /**
     * Hurle du lycanthrope, ce qui peut affecter les autres lycanthropes dans la meute ou la colonie
     * @param type Le type de hurlement
     */
    public void howl(Howl.HowlType type) {
        Howl howl = new Howl(this, type);
        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName() + " hurle : AOUUUUU ! (" + type + ") ");

        if (this.colony != null) {
            this.colony.broadcastHowl(howl);
        }
    }

    private void respond(Howl.HowlType type) {
        Howl response = new Howl(this, type, true);
        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName() + " répond : AOUUUUU ! (" + type + ") ");

        if (this.colony != null) {
            this.colony.broadcastHowl(response);
        }
    }

    /**
     * Réagit à un hurlement d'un autre lycanthrope
     * @param howl Le hurlement reçu
     */
    public void hearHowl(Howl howl) {
        if (howl == null || howl.getHowler() == this) {
            return;
        }

        if (howl.isResponse()) {
            return;
        }

        switch (howl.getType()) {
            case PACK -> {
                if (this.pack != null && this.pack != howl.getHowler().getPack()) {
                    respond(Howl.HowlType.PACK);
                } else if (this.pack != null) {
                    respond(Howl.HowlType.PACK);
                }
            }
            case DOMINANT -> {
                if (getRank() == Rank.OMEGA
                        || (getRank() != null
                        && howl.getHowler().getRank() != null
                        && getRank().getValue() > howl.getHowler().getRank().getValue())) {
                    respond(Howl.HowlType.AGGRESSIVE);
                } else {
                    respond(Howl.HowlType.SUBMISSIVE);
                }
            }
            case SUBMISSIVE, AGGRESSIVE -> {
                // Ces réponses sont des messages finaux : elles ne déclenchent pas de réponse.
            }
        }
    }

    /**
     * Tente de dominer un autre lycanthrope
     * @param other L'autre lycanthrope
     * @return true si la domination est réussie, false sinon
     */
    public boolean domination(Werewolf other) {
        if (other == null || this.getRank() == null || other.getRank() == null) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "La domination est impossible sans rang hiérarchique.");
            return false;
        }

        // Impossible de dominer la femelle alpha
        if (other.getRank() == Rank.ALPHA && other.getGender().equals(Gender.F)) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Impossible : c'est la femelle alpha !");
            return false;

        // Impossible quand l'adversaire est trop fort
        } else if (other.getRank() != Rank.OMEGA && impetuosityFactor * strength <= other.getStrength()) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Impossible : l'adversaire semble trop fort...");
            this.dominationFactor -= 1;
            if (this.pack != null) { // Lance aggression
                Howl aggression = new Howl(other, Howl.HowlType.AGGRESSIVE);
                TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, other.getName() + " devient agressif envers " + this.getName());
            }
            return false;

        // Domination réussie
        } else if (other.getRank() == Rank.OMEGA || other.getLevel() < this.getLevel()) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Domination");
            this.dominationFactor++;
            other.dominationFactor--;

            if (other.getRank() == Rank.OMEGA) {
                return true;
            }

            if (other.getRank() == Rank.ALPHA && other.getGender().equals(Gender.M)
                    && this.ageCat == AgeCat.ADULT && this.pack != null) {
                this.pack.setAlpha(this);
                return true;
            }
            if (this.getRank().ordinal() > other.getRank().ordinal()) {
                Rank tmp = this.getRank();
                this.setRank(other.getRank());
                other.setRank(tmp);
                TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Rang échangé : " + this.getRank());
                calculateLevel();
                TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Niveau : " + this.getLevel());
                return true;
            }
        }
        return false;
    }

    /**
     * Rend un lycanthrope solitaire
     */
    public void loneWolf() {
        if (this.pack != null) {
            this.pack.removeMember(this);
        }
        if (this.pack != null && this.pack.getColony() != null) {
            this.pack.getColony().addLoneWerewolf(this);
            this.colony = this.pack.getColony();
        }
        this.pack = null;
        this.rank = null;
        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName() + " est maintenant un lycanthrope solitaire.");
    }

    /**
     * Transforme le lycanthrope en humain ou vice versa
     */
    public boolean transform() {
        boolean isWerewolf = this.getRace().equals("Werewolf");

        if (isWerewolf) {
            this.setRace("Human");
            int leaveChance = Math.max(10, Math.min(90, this.level * 5));

            if (rd(100) < leaveChance) {
                leavePackAndEnclosure();
                TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName()
                        + " quitte définitivement sa meute et son enclos.");
                return true;
            }
        }

        if (!isWerewolf) {
            this.setRace("Werewolf");
        }

        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName() + " se transforme en " + this.getRace() + "!");
        return false;
    }

    public boolean transform(boolean forceLeave) {
        if (!this.getRace().equals("Werewolf")) {
            this.setRace("Werewolf");
            return false;
        }

        this.setRace("Human");
        if (forceLeave) {
            leavePackAndEnclosure();
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, this.getName() + " quitte définitivement sa meute et son enclos.");
            return true;
        }
        return false;
    }

    private void leavePackAndEnclosure() {
        if (this.pack != null) {
            if (this.pack.getCouple().getMale() == this) {
                replaceDepartedAlphaMale();
            } else if (this.pack.getCouple().getFemale() == this) {
                replaceDepartedAlphaFemale();
            } else {
                this.pack.removeMember(this);
            }
        }

        if (this.colony != null) {
            this.colony.removeWerewolf(this);
        }

        if (this.getCurrentBuilding() != null) {
            this.getCurrentBuilding().removeCharacter(this);
        }

        this.pack = null;
        this.colony = null;
        this.rank = null;
    }

    private void replaceDepartedAlphaMale() {
        Werewolf replacement = null;
        for (Werewolf member : this.pack.getMembers()) {
            if (member != this && member.getGender() == Gender.M
                    && member.getAgeCat() == AgeCat.ADULT && (replacement == null || member.getStrength() > replacement.getStrength())) {
                replacement = member;
            }
        }

        this.pack.removeMember(this);
        if (replacement != null) {
            this.pack.removeMember(replacement);
            replacement.setRank(Rank.ALPHA);
            this.pack.getCouple().setMale(replacement);
        }
    }

    private void replaceDepartedAlphaFemale() {
        Werewolf replacement = null;
        for (Werewolf member : this.pack.getMembers()) {
            if (member != this && member.getGender() == Gender.F
                    && member.getAgeCat() == AgeCat.ADULT && (replacement == null || member.getLevel() > replacement.getLevel())) {
                replacement = member;
            }
        }

        this.pack.removeMember(this);
        if (replacement != null) {
            this.pack.removeMember(replacement);
            replacement.setRank(Rank.ALPHA);
            this.pack.getCouple().setFemale(replacement);
        }
    }
}
