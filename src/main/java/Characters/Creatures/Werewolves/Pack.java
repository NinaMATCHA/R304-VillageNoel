package Characters.Creatures.Werewolves;

import java.util.ArrayList;
import Characters.SimulatorCharacter.Gender;
import Characters.SimulatorCharacter;
import Building.SimulatorBuilding;
import Building.Enclosure;
import Utils.TurnMessages;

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
        couple.getMale().setRank(Rank.ALPHA);
        couple.getMale().setPack(this);
        couple.getFemale().setRank(Rank.ALPHA);
        couple.getFemale().setPack(this);
        for (Werewolf member : members) {
            member.setPack(this);
        }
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

        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Le couple alpha se reproduit !");
        int nbBaby = rd(7) + 1;
        Rank litterRank = hasGamma() ? Rank.GAMMA : Rank.BETA;

        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Le couple alpha a eu " + nbBaby + " bebes !");
        for (int i = 0; i < nbBaby; i++) {
            Werewolf baby = new Werewolf(
                    "Louveteau " + (i + 1),
                    rd(2) == 0 ? Gender.M : Gender.F,
                    0,
                    50,
                    100,
                    0,
                    AgeCat.YOUNG,
                    rd(5) + 1,
                    3,
                    litterRank,
                    rd(3) + 1,
                    this
            );
            members.add(baby);
        }
    }

    private boolean hasGamma() {
        if (couple.getMale().getRank() == Rank.GAMMA
                || couple.getFemale().getRank() == Rank.GAMMA) {
            return true;
        }

        for (Werewolf member : members) {
            if (member.getRank() == Rank.GAMMA) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("Chef de meute :");
        string.append(couple.getMale());
        string.append(" ");
        string.append(couple.getFemale());
        string.append(" ");
        string.append("\n Membres : ");
        for (Werewolf member : members) {
            string.append(member.getName());
            string.append(" ");
        }
        return string.toString();
    }

    public void addMember(Werewolf member) {
        this.members.add(member);
        member.setPack(this);
        if (colony != null) {
            member.setColony(colony);
        }
    }

    public void removeMember(Werewolf member) {
        this.members.remove(member);
    }

    public void setAlphaCouple(AlphaCouple couple) {
        this.couple = couple;
    }

    public void movePack(SimulatorBuilding destination) {
        if (couple.getMale().getCurrentBuilding() == destination) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Le couple alpha est déjà dans ce bâtiment.");
            return;
        }

        ArrayList<Werewolf> packMembers = new ArrayList<>();
        packMembers.add(couple.getMale());
        packMembers.add(couple.getFemale());
        packMembers.addAll(members);

        int charactersToMove = 0;
        String enclosureRace = null;
        if (destination instanceof Enclosure && destination.getCurrentCapacity() > 0) {
            enclosureRace = destination.getPresentCharacters().get(0).getRace();
        }

        for (Werewolf werewolf : packMembers) {
            if (werewolf.getCurrentBuilding() != destination) {
                if (destination instanceof Enclosure) {
                    if (enclosureRace == null) {
                        enclosureRace = werewolf.getRace();
                    } else if (!enclosureRace.equals(werewolf.getRace())) {
                        TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS,
                                "L'enclos ne peut pas accueillir toute la meute : ses membres doivent être de la même race.");
                        return;
                    }
                } else if (!destination.canAccept(werewolf)) {
                    TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Le bâtiment ne peut pas accueillir toute la meute.");
                    return;
                }
                charactersToMove++;
            }
        }

        int availableCapacity = destination.getMaxCapacity() - destination.getCurrentCapacity();
        if (charactersToMove > availableCapacity) {
            TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, "Le bâtiment ne peut pas accueillir la meute.");
            return;
        }

        for (Werewolf werewolf : packMembers) {
            SimulatorBuilding startingBuilding = werewolf.getCurrentBuilding();
            werewolf.move(destination);
            if (startingBuilding != destination && werewolf.getCurrentBuilding() == destination) {
                TurnMessages.add(TurnMessages.Category.DEPLACEMENTS,
                        werewolf.getName() + " s'est déplacé dans : " + destination.getClass().getSimpleName());
            }
        }
    }

    /**
     * Met à jour le couple alpha de la meute et dechronne l'ancien couple alpha
     * 
     * @param male   Le lycanthrope mâle du couple alpha
     */
    public void setAlpha(Werewolf male) {
        Werewolf alphaDechu = this.couple.getMale();
        if (alphaDechu != male) {
            if (rd(10) < 5) {
                TurnMessages.add(TurnMessages.Category.LOUPS_GAROUS, alphaDechu.getName() + " a decide de quitter la meute !");
                alphaDechu.loneWolf();
            } else {
                addMember(alphaDechu);
                alphaDechu.setRank(Rank.BETA);
            }
        }
        this.couple.setMale(male);
        removeMember(male);
        male.setRank(Rank.ALPHA);
        Werewolf strongestFemale = this.couple.getFemale();
        for (Werewolf member : members) {
            if (member.getGender() == Gender.F
                    && member.getAgeCat() == AgeCat.ADULT
                    && member.getLevel() > strongestFemale.getLevel()) {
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
            if (member.getAgeCat() == AgeCat.ADULT && member.getDominationFactor() < 1) {
                member.setRank(Rank.OMEGA);
                continue;
            }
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
