package Characters.Creatures.Werewolves;
import java.util.Random;
import java.util.List;
import Characters.SimulatorCharacter.Gender;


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
        int nbBaby = random.nextInt(7);
        System.out.println("Le couple alpha a eu " + nbBaby + " bébés !");
        for (int i = 0; i < nbBaby; i++) {
            int gender = random.nextInt(2);
            
            if (gender == 0) {
                members.add(new Werewolf("Ewan", Gender.M, 0, 10, false, 10, AgeCat.ADULT, 10, 10, Rank.ALPHA, 10, null));
            } else {
                members.add(new Werewolf("Bébé", Gender.F, 0, 10, false, 10, AgeCat.YOUNG, 10, 10, Rank.ALPHA, 10, null));
            }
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
        for (Werewolf member : members) {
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

    public AlphaCouple getCouple() {
        return couple;
    }

    public List<Werewolf> getMembers() {
        return members;
    }
}
