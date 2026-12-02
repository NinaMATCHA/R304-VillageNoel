package Characters.Creatures.Werewolves;

public class Clan {
    private String name;
    private List<Pack> packs;

    public Clan(String name, List<Pack> packs) {
        this.name = name;
        this.packs = packs;
    }

    public String getName() {
        return name;
    }

    public List<Pack> getPacks() {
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
                if (member.domination(male) && member.getGender() == Gender.MALE) {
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

    public void  generateHowls() {
        // genere hurlements pour chaque meute
    }

    public void transformWerewolves() {
        // transforme les humains en loup-garou
    }
}