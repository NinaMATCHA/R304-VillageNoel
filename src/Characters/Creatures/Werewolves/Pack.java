package Characters.Creatures.Werewolves;
import java.util.Random;

public class Pack {
    private AlphaCouple couple;
    private List<Werewolf> members;

    public Pack(AlphaCouple couple, List<Werewolf> members) {
        this.couple = couple;
        this.members = members;
    }

    public void reproduce(Werewolf male, Werewolf female) {
        System.out.println("Le couple alpha se reproduit !");
        Random random = new Random();
        int nbBaby = random.nextInt(7 - 1) + 1;
        System.out.println("Le couple alpha a eu " + nbBaby + " bébés !");
        for (int i = 0; i < nbBaby; i++) {
            members.add(new Werewolf("sex", 10, 10, 10, "clan"));
        }
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("Chef de meute :");
        string.append(couple.getMale());
        string.append(" ");
        string.append(couple.getFemale());
        string.append(" ");
        string.append("Membres : ");
        for (String member : members) {
            string.append(member.getName());
            string.append(" ");
        }
        return string.toString();
    }

    public void setAlphaCouple(AlphaCouple couple) {
        this.couple = couple;
    }

    public void setAlpha(Werewolf male) {
        this.couple.setMale(male);
    }

    public void newHierarchy(AlphaCouple newAlpha) {
        this.members.add(couple.getMale());
        this.members.add(couple.getFemale());
        this.couple = newAlpha;
        this.members.remove(newAlpha.getMale());
        this.members.remove(newAlpha.getFemale());
    }
}
