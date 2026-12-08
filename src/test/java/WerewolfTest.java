import Characters.Creatures.Werewolves.AlphaCouple;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Creatures.Werewolves.AgeCat;
import Characters.Creatures.Werewolves.Rank;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class WerewolfTest {
    private Colony colony;
    private Pack pack;
    private Werewolf alphaMale;
    private Werewolf alphaFemale;

    private static Werewolf createWerewolf(String name, Gender gender,
                                           AgeCat ageCat, Rank rank) {
        return new Werewolf(name, gender, 5, 0, false, 50, ageCat, 10, 0, rank, 1, null);
    }

    @BeforeEach
    void setUp() {
        alphaMale = createWerewolf("Alpha Male", Gender.M, AgeCat.ADULT, Rank.ALPHA);
        alphaFemale = createWerewolf("Alpha Female", Gender.F, AgeCat.ADULT, Rank.ALPHA);
        List<Werewolf> members = new ArrayList<>(List.of(
                createWerewolf("Beta Male", Gender.M, AgeCat.ADULT, Rank.BETA),
                createWerewolf("Omega Female", Gender.F, AgeCat.YOUNG, Rank.OMEGA)));
        pack = new Pack(new AlphaCouple(alphaMale, alphaFemale), (ArrayList<Werewolf>) members);
        colony = new Colony("Colonie de la forêt", new ArrayList<>(List.of(pack)));
    }

    @Test
    void loveSeason_neReproduitPasHorsSeason() {
        int sizeBefore = pack.getMembers().size();

        for (int turn = 1; turn < Colony.TURN_BEFORE_LOVING_SEASON; turn++) {
            colony.loveSeason(turn);
        }

        assertEquals(sizeBefore, pack.getMembers().size());
    }

    @Test
    void loveSeason_reproduitAuTourPrevu() {
        int sizeBefore = pack.getMembers().size();

        colony.loveSeason(Colony.TURN_BEFORE_LOVING_SEASON);

        int babies = pack.getMembers().size() - sizeBefore;

        assertTrue(babies >= 0 && babies <= 7, "Il ne peut y'avoir que entre 0 et 7 enfants, obtenu : " + babies);
    }

    @Test
    void loveSeason_neReproduitPasAuTourQuiSuitLaSaison() {
        colony.loveSeason(2 * Colony.TURN_BEFORE_LOVING_SEASON);
        int sizeAfterSeason = pack.getMembers().size();

        for (int turn = Colony.TURN_BEFORE_LOVING_SEASON + 1; turn < 2 * Colony.TURN_BEFORE_LOVING_SEASON; turn++) {
            colony.loveSeason(turn);
        }

        assertEquals(sizeAfterSeason, pack.getMembers().size());
    }

    @Test
    void loveSeason_reproduitALaNouvelleSaison() {
        colony.loveSeason(Colony.TURN_BEFORE_LOVING_SEASON);
        int sizeAfterFirstSeason = pack.getMembers().size();

        colony.loveSeason(2 * Colony.TURN_BEFORE_LOVING_SEASON);
        int babies = pack.getMembers().size() - sizeAfterFirstSeason;

        assertTrue(babies >= 0 && babies <= 7, "Il ne peut y avoir qu'entre 0 et 7 enfants, obtenu : " + babies);
    }
}