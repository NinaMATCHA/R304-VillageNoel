package Characters.Creatures.Werewolves;

import java.util.ArrayList;
import Characters.SimulatorCharacter.Gender;
import static Utils.Generate.rd;

public class Pack {
    private AlphaCouple couple;
    private ArrayList<Werewolf> members;

    public enum Race {
        GREY_WOLF,
        BLACK_WOLF,
        WHITE_WOLF
    }

    public Pack(AlphaCouple couple, ArrayList<Werewolf> members) {
        this.couple = couple;
        this.members = members;
    }

    public void reproduce(Werewolf male, Werewolf female) {
        System.out.println("Le couple alpha se reproduit !");
        int nbBaby = rd(7);
        if (nbBaby != 0) {
            System.out.println("Le couple alpha a eu " + nbBaby + " bebes !");
            for (int i = 0; i < nbBaby; i++) {
                Werewolf baby = new Werewolf(
                        "Louveteau " + (i + 1),
                        rd(2) == 0 ? Gender.M : Gender.F,
                        0,
                        0,
                        false,
                        0,
                        Werewolf.AgeCat.YOUNG,
                        rd(5) + 1,
                        0,
                        Werewolf.Rank.OMEGA,
                        rd(3) + 1,
                        this
                );
                members.add(baby);
            }
        } else {
            System.out.println("Le couple n'a pas eu de bebe :c");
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
        // TODO : Ameliorer
        this.members.add(couple.getMale());
        this.members.add(couple.getFemale());
        this.couple = newAlpha;
        this.members.remove(newAlpha.getMale());
        this.members.remove(newAlpha.getFemale());
    }

    public AlphaCouple getCouple() {
        return couple;
    }

    public ArrayList<Werewolf> getMembers() {
        return members;
    }
}
