package Characters.Creatures.Werewolves;

import Characters.SimulatorCharacter;
import Building.SimulatorBuilding;
import Utils.TurnMessages;

import static Utils.Generate.*;

import java.util.ArrayList;


/**
 * Représente une colonie de loups-garous.
 */
public class Colony {
    private String name;
    private ArrayList<Pack> packs;
    private ArrayList<Werewolf> loneWerewolves;

    public static final int TURN_BEFORE_LOVING_SEASON = 4;

    /**
     * Constructeur de la classe Colony
     * 
     * @param name
     * @param packs
     * @param loneWerewolves
     */
    public Colony(String name, ArrayList<Pack> packs, ArrayList<Werewolf> loneWerewolves) {
        this.name = name;
        this.packs = packs;
        this.loneWerewolves = loneWerewolves;
        linkWerewolves();
    }

    /**
     * Constructeur de la classe Colony sans loups-garous solitaires
     * 
     * @param name
     * @param packs
     */
    public Colony(String name, ArrayList<Pack> packs) {
        this.name = name;
        this.packs = packs;
        this.loneWerewolves = new ArrayList<>();
        linkWerewolves();
    }

    private void linkWerewolves() {
        for (Pack pack : packs) {
            pack.setColony(this);
            pack.getCouple().getMale().setColony(this);
            pack.getCouple().getMale().setPack(pack);
            pack.getCouple().getFemale().setColony(this);
            pack.getCouple().getFemale().setPack(pack);
            for (Werewolf member : pack.getMembers()) {
                member.setColony(this);
                member.setPack(pack);
            }
        }
        for (Werewolf loneWerewolf : loneWerewolves) {
            loneWerewolf.setColony(this);
        }
    }

    public String getName() {
        return name;
    }

    public ArrayList<Pack> getPacks() {
        return packs;
    }

    public ArrayList<Werewolf> getLoneWerewolves() {
        return loneWerewolves;
    }

    public ArrayList<Werewolf> getAllWerewolves() {
        ArrayList<Werewolf> allWerewolves = new ArrayList<>();
        for (Pack pack : packs) {
            allWerewolves.addAll(pack.getMembers());
            allWerewolves.add(pack.getCouple().getMale());
            allWerewolves.add(pack.getCouple().getFemale());
        }
        allWerewolves.addAll(loneWerewolves);
        return allWerewolves;
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("Nom du clan : ");
        string.append(name);
        string.append("\n");
        for (Pack pack : packs) {
            string.append(pack.toString());
            string.append("\n");
        }
        return string.toString();
    }

    public void newPack(Pack newPack) {
        this.packs.add(newPack);
        newPack.setColony(this);
        newPack.getCouple().getMale().setColony(this);
        newPack.getCouple().getMale().setPack(newPack);
        newPack.getCouple().getFemale().setColony(this);
        newPack.getCouple().getFemale().setPack(newPack);
        for (Werewolf member : newPack.getMembers()) {
            member.setColony(this);
            member.setPack(newPack);
        }
    }

    public void removePack(Pack pack) {
        this.packs.remove(pack);
        pack.setColony(null);
    }

    public void addLoneWerewolf(Werewolf werewolf) {
        this.loneWerewolves.add(werewolf);
    }

    public void removeLoneWerewolf(Werewolf werewolf) {
        this.loneWerewolves.remove(werewolf);
    }

    public void removeWerewolf(Werewolf werewolf) {
        removeLoneWerewolf(werewolf);
        for (Pack pack : new ArrayList<>(packs)) {
            if (pack.getMembers().contains(werewolf)) {
                pack.removeMember(werewolf);
            }
        }
    }

    /**
    * Simule la saison de l'amour pour chaque meute
    * 
    * @param turn Le numéro du tour actuel
    */
    public void loveSeason(int turn) {
        if (turn % TURN_BEFORE_LOVING_SEASON != 0) {
                return;
        } else {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "La saison des amoureux commence chez les lycanthropes !");
            Pack pack = choose(packs);
            Werewolf male = pack.getCouple().getMale();
            Werewolf female = pack.getCouple().getFemale();
            pack.reproduce(male, female);
        }
    }

    /**
     * Simule l'évolution des meutes
     */
    public void evolvePacks() {
        for (Pack pack : packs) {
            pack.updateHierarchy();
        }
        checkForNewPack();
        ArrayList<Werewolf> rankedWerewolves = new ArrayList<>();
        for (Werewolf werewolf : getAllWerewolves()) {
            if (werewolf.getRank() != null && werewolf.getRace().equals("Werewolf")) {
                rankedWerewolves.add(werewolf);
            }
        }
        if (rankedWerewolves.size() < 2) {
            return;
        }

        int i = 0;
        while (tryChance(50, 10, i)) {
            Werewolf member = choose(rankedWerewolves);
            Werewolf other = choose(rankedWerewolves);
            if (member != other) {
                member.domination(other);
            }
            i++;
        }
    }

    /**
     * Rend plus agé les membres de chaque meute et adapte leur catégorie d'age
     */
    public void ageWerewolves() {
        for (Pack pack : packs) {
            for (Werewolf member : pack.getMembers()) {
                member.setAge(member.getAge() + 1);
                if (member.getAge() > 10 && member.getAgeCat() == AgeCat.YOUNG) {
                    member.setAgeCat(AgeCat.ADULT);
                } else if (member.getAge() > 20 && member.getAgeCat() == AgeCat.ADULT) {
                    member.setAgeCat(AgeCat.OLD);
                }
            }
        }
    }


    /**
     * Genere hurlements pour chaque meute
     */
    public void generateHowls() {
        int i = 0;
        Howl.HowlType type = null;
        while (tryChance(50, 10, i)) {
            Werewolf member = choose(getAllWerewolves());
            switch (rd(4)) {
                case 0 -> type = Howl.HowlType.PACK;
                case 1 -> type = Howl.HowlType.AGGRESSIVE;
                case 2 -> type = Howl.HowlType.SUBMISSIVE;
                case 3 -> type = Howl.HowlType.DOMINANT;
            }
            member.howl(type);
            i++;
        }
    }

    /**
     * Transforme quelques lycanthropes de chaque meute
     */
    public void transformWerewolves() {
        int i = 0;
        while (tryChance(50, 10, i)) {
            Werewolf member = choose(getAllWerewolves());
            member.transform();
            i++;
        }
    }

    /**
     * Diffuse un hurlement à tous les membres de la colonie
     * 
     * @param howl Le hurlement à diffuser
     */
    public void broadcastHowl(Howl howl) {
        for (Werewolf member : getAllWerewolves()) {
            member.hearHowl(howl);
        }
    }

    /**
     * Verifie si deux loups du sexe opposes sont solitaires, au meme endroit sans meute
     * autour d'eux ce qui cree un nouveau couple et une nouvelle meute
     */
    public void checkForNewPack() {
        ArrayList<Werewolf> loneMales = new ArrayList<>();
        ArrayList<Werewolf> loneFemales = new ArrayList<>();

        for (Werewolf werewolf : loneWerewolves) {
            if (werewolf.getGender() == Werewolf.Gender.M) {
                loneMales.add(werewolf);
            } else {
                loneFemales.add(werewolf);
            }
        }

        ArrayList<SimulatorBuilding> placesWithPack = new ArrayList<>();
        for (Pack pack : packs) {
            if (!placesWithPack.contains(pack.getCouple().getMale().getCurrentBuilding())) {
                placesWithPack.add(pack.getCouple().getMale().getCurrentBuilding());
            }
        }

        for (Werewolf male : loneMales) {
            for (Werewolf female : loneFemales) {
                if (male.getCurrentBuilding() == female.getCurrentBuilding() && !placesWithPack.contains(male.getCurrentBuilding())) {
                    Pack newPack = new Pack(new AlphaCouple(male, female), new ArrayList<>());
                    this.newPack(newPack);
                    this.removeLoneWerewolf(male);
                    this.removeLoneWerewolf(female);
                    TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Un nouveau couple de loups-garous a été formé : " + male.getName() + " et " + female.getName());
                    break;
                }
            }
        }
    }
}