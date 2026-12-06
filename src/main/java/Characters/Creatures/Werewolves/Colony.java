package Characters.Creatures.Werewolves;

import Characters.SimulatorCharacter;
import static Utils.Generate.tryChance;
import static Utils.Generate.choose;
import java.util.ArrayList;

public class Colony {
    private String name;
    private ArrayList<Pack> packs;

    public static final int TURN_BEFORE_LOVING_SEASON = 4;

    public Colony(String name, ArrayList<Pack> packs) {
        this.name = name;
        this.packs = packs;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Pack> getPacks() {
        return packs;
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
    }

    public void removePack(Pack pack) {
        this.packs.remove(pack);
    }

    /**
     * Simule la saison de l'amour pour chaque meute
     */
    public void loveSeason(int turn) {
        // TODO : Integrer generate
        // TODO : GERER LE CAS SI IL Y A 0 BEBE
        for (Pack pack : packs) {
            if (turn % TURN_BEFORE_LOVING_SEASON != 0) {
                return;
            } else {
                System.out.println("La saison des amoureux commence !");
                Werewolf male = pack.getCouple().getMale();
                Werewolf female = pack.getCouple().getFemale();
                pack.reproduce(male, female);
            }
        }
    }

    /**
     * Simule l'évolution des meutes
     */
    public void evolvePacks() {
        // TODO : Integrer generate
        for (Pack pack : packs) {
            Werewolf male = pack.getCouple().getMale();
            Werewolf female = pack.getCouple().getFemale();
            for ( Werewolf member : pack.getMembers()) {
                if (member.domination(male) && member.getGender().equals(SimulatorCharacter.Gender.M)) {
                    pack.newHierarchy(new AlphaCouple(member, female));
                }
            }
        }
    }

    /**
     * Rend plus agé les membres de chaque meute et adapte leur catégorie d'age
     */
    public void ageWerewolves() {
        for (Pack pack : packs) {
            for (Werewolf member : pack.getMembers()) {
                member.setAge(member.getAge() + 1);
                if (member.getAge() > 10 && member.getAgeCat() == Werewolf.AgeCat.YOUNG) {
                    member.setAgeCat(Werewolf.AgeCat.ADULT);
                } else if (member.getAge() > 20 && member.getAgeCat() == Werewolf.AgeCat.ADULT) {
                    member.setAgeCat(Werewolf.AgeCat.OLD);
                }
            }
        }
    }

    /**
     * Genere hurlements pour chaque meute
     */
    public void generateHowls() {
        // TODO : Integrer generate et gerer mieux les hurlements
        int i = 0;
        Howl.HowlType type;
        for (Pack pack : packs) {
            while (tryChance(75, 15, i)) {    
                type = Howl.HowlType.PACK;
                Werewolf member = choose(pack.getMembers());
                member.howl(new Howl(member, type));
            i++;
            }
        }
    }

    /**
     * Transforme quelques loups-garous de chaque meute
     */
    public void transformWerewolves() {
        for (Pack pack : packs) {
            int i = 0;
            while (tryChance(50, 10, i)) {
                Werewolf member = choose(pack.getMembers());
                member.transform();
                i++;
            }
        }
    }
}