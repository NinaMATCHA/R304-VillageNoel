package Characters.Creatures.Werewolves;

import java.util.ArrayList;
import Characters.SimulatorCharacter.Gender;
import Characters.SimulatorCharacter;
import Building.SimulatorBuilding;
import static Utils.Generate.rd;

/**
* Représente une meute de loups-garous.
*/
public class Pack {
    private AlphaCouple couple;
    private ArrayList<Werewolf> members;
    private Colony colony;

    /**
     * Constructeur de la classe Pack
     * 
     * @param couple  Le couple alpha de la meute
     * @param members Les membres de la meute
     */
    public Pack(AlphaCouple couple, ArrayList<Werewolf> members) {
        this.couple = couple;
        this.members = members;
        this.colony = null;
    }

    /**
     * Constructeur de la classe Pack avec une colonie
     * 
     * @param couple  Le couple alpha de la meute
     * @param members Les membres de la meute
     * @param colony  La colonie à laquelle appartient la meute
     */
    public Pack(AlphaCouple couple, ArrayList<Werewolf> members, Colony colony) {
        this.couple = couple;
        this.members = members;
        this.colony = colony;
    }

    public void setColony(Colony colony) {
        this.colony = colony;
    }

    public Colony getColony() {
        return colony;
    }

    /**
    * Simule la reproduction du couple alpha de la meute
    *
    * @param male   Le lycanthrope mâle du couple alpha
    * @param female Le lycanthrope femelle du couple alpha
    */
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
                        AgeCat.YOUNG,
                        rd(5) + 1,
                        3,
                        Rank.GAMMA,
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

    public void addMember(Werewolf member) {
        this.members.add(member);
    }

    public void removeMember(Werewolf member) {
        this.members.remove(member);
    }

    public void setAlphaCouple(AlphaCouple couple) {
        this.couple = couple;
    }

    public void movePack(SimulatorBuilding destination) {
        if (couple.getMale().getCurrentBuilding() == destination) {
            System.out.println("Le couple alpha est deja dans ce batiment.");
            return;
        }
        if (!destination.canAccept(couple.getMale())) {
            System.out.println("Le batiment ne peut pas accueillir la meute.");
            return;
        }
        couple.getMale().move(destination);
        couple.getFemale().move(destination);
        for (Werewolf member : members) {
            member.move(destination);
            System.out.println(member.getName() + " s'est deplace dans : " + destination.getClass().getSimpleName());
        }
    }

    /**
     * Met à jour le couple alpha de la meute et dechronne l'ancien couple alpha
     * 
     * @param male   Le lycanthrope mâle du couple alpha
     * @param female Le lycanthrope femelle du couple alpha
     */
    public void setAlpha(Werewolf male) {
        Werewolf alphaDechu = this.couple.getMale();
        if(rd(10) < 5) {
            System.out.println(alphaDechu.getName() + " a décidé de quitter la meute !");
            alphaDechu.loneWolf();
        } else {
            addMember(alphaDechu);
        }
        this.couple.setMale(male);
        removeMember(male);
        male.setRank(Rank.ALPHA);
        Werewolf strongestFemale = this.couple.getFemale();
        for (Werewolf member : members) {
            if (member.getGender() == Gender.F && member.getLevel() > strongestFemale.getLevel()) {
                strongestFemale = member;
            }
        }
        strongestFemale.setRank(Rank.ALPHA);
        this.couple.setFemale(strongestFemale);
        removeMember(strongestFemale);
    }

    /**
     * Met à jour la hiérarchie de la meute en fonction des facteurs de domination et de force des membres
     */
    public void updateHierarchy() {
        for (Werewolf member : members) {
            if (member.getDominationFactor() <  1) {
                boolean memeSexe = false;
                for (Werewolf other : members) {
                    if (member.getGender() == other.getGender()) {
                        memeSexe = true;
                    }
                }
                if (!memeSexe) {
                    member.setRank(Rank.OMEGA);
                }
            } else if(member.getDominationFactor() > 3 && member.getRank() == Rank.GAMMA) {
                member.setRank(Rank.BETA);
            } else if(member.getStrength() > 10 && member.getRank() == Rank.OMEGA) {
                member.setRank(Rank.GAMMA);
                member.setDominationFactor(1);
            }
        }
    }

    public void broadcastHowl(Howl howl) {
        this.colony.broadcastHowl(howl);
    }

    public AlphaCouple getCouple() {
        return couple;
    }

    public ArrayList<Werewolf> getMembers() {
        return members;
    }
}
