package Characters.Creatures.Werewolves;
import java.util.Random;
import Characters.SimulatorCharacter.Gender;
import Characters.SimulatorCharacter;
import java.util.ArrayList;

public class SimulatorColony {
    private String name;
    private ArrayList<Pack> packs;

    public SimulatorColony(String name, ArrayList<Pack> packs) {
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

    public void loveSeason() {
        for (Pack pack : packs) {
            Werewolf male = pack.getCouple().getMale();
            Werewolf female = pack.getCouple().getFemale();
            pack.reproduce(male, female);
        }
    }

    public void evolvePacks() {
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

    public void ageWerewolves() {
        // Rend plus agé les membres de chaque meute
        for (Pack pack : packs) {
            for (Werewolf member : pack.getMembers()) {
                member.setAge(member.getAge() + 1);
            }
        }
    }

    public void generateHowls() {
        // genere hurlements pour chaque meute
        Random random = new Random();
        for (Pack pack : packs) {
            for (Werewolf member : pack.getMembers()  ) {
                Howl.HowlType type;
                int rand = random.nextInt(3);
                if (rand == 0) {
                    type = Howl.HowlType.LONELY;
                } else if (rand == 1) {
                    type = Howl.HowlType.PACK;
                } else {
                    type = Howl.HowlType.ALPHA;
                }
                member.howl(new Howl(member, type));
            }
        }
    }

    public void transformWerewolves() {
        // transforme les humains en loup-garou
        for (Pack pack : packs) {
            for (Werewolf member : pack.getMembers()) {
                if (member.getAge() >= 18 && member.getAge() <= 30) {
                    member.transform();
                }
            }
        }
    }
}