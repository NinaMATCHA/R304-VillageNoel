import Building.Cleanliness;
import Building.Enclosure;
import Building.Playground;
import Characters.Creatures.Werewolves.AlphaCouple;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Pack;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Creatures.Werewolves.AgeCat;
import Characters.Creatures.Werewolves.Rank;
import Characters.Creatures.Werewolves.Howl;
import Characters.SimulatorCharacter.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class WerewolfTest {
    private Colony colony;
    private Pack pack;
    private Werewolf alphaMale;
    private Werewolf alphaFemale;

    private static Werewolf createWerewolf(String name, Gender gender,
                                           AgeCat ageCat, Rank rank) {
        return new Werewolf(name, gender, 5, 0, 100, 50, ageCat, 10, 0, rank, 1, null);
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

    @Test
    void reproduction_creeEntreUnEtSeptBebes() {
        int sizeBefore = pack.getMembers().size();

        pack.reproduce(alphaMale, alphaFemale);

        int babies = pack.getMembers().size() - sizeBefore;
        assertTrue(babies >= 1 && babies <= 7,
                "Une portée doit contenir entre 1 et 7 enfants, obtenu : " + babies);
    }

    @Test
    void reproduction_utiliseLeRangBetaSiAucunGammaExiste() {
        pack.reproduce(alphaMale, alphaFemale);

        for (int i = pack.getMembers().size() - 1; i >= 2; i--) {
            assertEquals(Rank.BETA, pack.getMembers().get(i).getRank());
        }
    }

    @Test
    void reproduction_utiliseLeRangGammaSiUnGammaExiste() {
        pack.addMember(createWerewolf("Gamma Female", Gender.F, AgeCat.YOUNG, Rank.GAMMA));

        pack.reproduce(alphaMale, alphaFemale);

        for (int i = pack.getMembers().size() - 1; i >= 3; i--) {
            assertEquals(Rank.GAMMA, pack.getMembers().get(i).getRank());
        }
    }

    @Test
    void hurlement_exposeSesCaracteristiques() {
        Howl howl = new Howl(alphaMale, Howl.HowlType.DOMINANT);

        assertEquals(alphaMale, howl.getHowler());
        assertEquals(Howl.HowlType.DOMINANT, howl.getType());
        assertFalse(howl.isResponse());
        assertTrue(howl.toString().contains("Alpha Male"));
    }

    @Test
    void hurlementDominantProvoqueUneSoumissionOuUneAgressivite() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            alphaMale.howl(Howl.HowlType.DOMINANT);
        } finally {
            System.setOut(originalOut);
        }

        assertTrue(output.toString().contains("répond"));
    }

    @Test
    void reponseDeHurlementNeDeclenchePasUneNouvelleReponse() {
        Howl response = new Howl(alphaMale, Howl.HowlType.SUBMISSIVE, true);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            alphaFemale.hearHowl(response);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("", output.toString());
    }

    @Test
    void setAlphaReplaceLancienMaleSansChangerLeCoupleSiPasDeNouvelleFemelle() {
        Werewolf challenger = pack.getMembers().get(0);

        pack.setAlpha(challenger);

        assertEquals(challenger, pack.getCouple().getMale());
        assertEquals(Rank.ALPHA, challenger.getRank());
        assertTrue(pack.getMembers().contains(alphaMale)
                || colony.getLoneWerewolves().contains(alphaMale));
        if (pack.getMembers().contains(alphaMale)) {
            assertEquals(Rank.BETA, alphaMale.getRank());
        } else {
            assertNull(alphaMale.getRank());
        }
        assertEquals(alphaFemale, pack.getCouple().getFemale());
    }

    @Test
    void dominationSurOmegaReussitSansChangerSesRangs() {
        Werewolf omega = pack.getMembers().get(1);
        int omegaFactorBefore = omega.getDominationFactor();
        int alphaFactorBefore = alphaMale.getDominationFactor();
        Rank omegaRankBefore = omega.getRank();
        Rank alphaRankBefore = alphaMale.getRank();

        boolean success = alphaMale.domination(omega);

        assertTrue(success);
        assertEquals(omegaFactorBefore - 1, omega.getDominationFactor());
        assertEquals(alphaFactorBefore + 1, alphaMale.getDominationFactor());
        assertEquals(omegaRankBefore, omega.getRank());
        assertEquals(alphaRankBefore, alphaMale.getRank());
    }

    @Test
    void updateHierarchyDeclareLesAdultesFaiblesCommeOmega() {
        Werewolf strongAdult = createWerewolf("Strong", Gender.M, AgeCat.ADULT, Rank.BETA);
        strongAdult.setStrength(20);
        Werewolf weakAdult = createWerewolf("Weak", Gender.F, AgeCat.ADULT, Rank.GAMMA);
        weakAdult.setDominationFactor(0);
        pack.addMember(strongAdult);
        pack.addMember(weakAdult);

        pack.updateHierarchy();

        assertEquals(Rank.OMEGA, weakAdult.getRank());
    }

    @Test
    void transformForceLeLycanthropeAQuitterMeuteEtEnclos() {
        Werewolf member = pack.getMembers().get(0);

        boolean left = member.transform(true);

        assertTrue(left);
        assertEquals("Human", member.getRace());
        assertNull(member.getPack());
        assertFalse(pack.getMembers().contains(member));
    }

    @Test
    void transformSansDepartChangeSeulementLaRace() {
        Werewolf member = pack.getMembers().get(0);

        boolean left = member.transform(false);

        assertFalse(left);
        assertEquals("Human", member.getRace());
        assertSame(pack, member.getPack());
    }

    @Test
    void dominationEstImpossiblePourUnLoupSansRang() {
        Werewolf loneWolf = pack.getMembers().get(0);
        loneWolf.loneWolf();

        assertNull(loneWolf.getRank());
        assertFalse(loneWolf.domination(alphaMale));
        assertDoesNotThrow(colony::evolvePacks);
    }

    @Test
    void movePackIgnoreUneDestinationQuiNAcceptePasTousSesMembres() {
        Enclosure enclosure = new Enclosure(50, 10, Cleanliness.BON, false);
        Werewolf resident = createWerewolf("Résident", Gender.M, AgeCat.ADULT, Rank.BETA);
        enclosure.welcomeCharacter(resident);

        Playground playground = new Playground(50, 10, Cleanliness.BON);
        playground.welcomeCharacter(alphaMale);
        playground.welcomeCharacter(alphaFemale);
        for (Werewolf member : pack.getMembers()) {
            playground.welcomeCharacter(member);
        }
        pack.getMembers().get(0).setRace("Human");

        assertTrue(enclosure.canAccept(alphaMale));
        assertFalse(enclosure.canAccept(pack.getMembers().get(0)));

        assertDoesNotThrow(() -> pack.movePack(enclosure));

        assertSame(playground, alphaMale.getCurrentBuilding());
        assertSame(playground, pack.getMembers().get(0).getCurrentBuilding());
        assertEquals(1, enclosure.getCurrentCapacity());
    }

    @Test
    void movePackNeFaitPasEntrerUneMeuteDeRacesDifferentesDansUnEnclosVide() {
        Enclosure enclosure = new Enclosure(50, 10, Cleanliness.BON, false);
        pack.getMembers().get(0).setRace("Human");

        assertDoesNotThrow(() -> pack.movePack(enclosure));

        assertEquals(0, enclosure.getCurrentCapacity());
        assertNull(alphaMale.getCurrentBuilding());
        assertNull(alphaFemale.getCurrentBuilding());
        assertNull(pack.getMembers().get(0).getCurrentBuilding());
    }
}