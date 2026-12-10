import Building.SimulatorBuilding;
import Building.Cleanliness;
import Characters.SimulatorCharacter;
import Characters.Creatures.Werewolves.Colony;
import Characters.Creatures.Werewolves.Werewolf;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class SantaClaus {
    private static final SantaClaus INSTANCE = new SantaClaus();

    private SantaClaus() {
        // Constructeur privé pour empêcher l'instanciation directe
    }

    public static SantaClaus getInstance() {
        return SantaClausHolder.INSTANCE;
    }

    private static class SantaClausHolder {
        private static final SantaClaus INSTANCE = new SantaClaus();
    }

    public void examineBat(SimulatorBuilding Building) {
        Building.showActualCharactersInBuildingAndBuildingInfo();
    }

    /**
     * Methode qui demande l'entretien d'un bâtiment
     * @param building
     */
    public void askCleanService(SimulatorBuilding building) {
        String buildingName = building.getClass().getSimpleName();
        if (building.getCleanliness() != Cleanliness.MAUVAIS) {
            System.out.println("L'entretien de " + buildingName + " n'est pas nécessaire : le bâtiment est "
                    + building.getCleanliness().name().toLowerCase() + ".");
            return;
        }
        if (!building.canBeCleanUp()) {
            System.out.println("L'entretien de " + buildingName + " est impossible : le bâtiment doit être vide.");
            return;
        }

        System.out.println("Le Père Noël demande à l'équipe d'entretien de nettoyer " + buildingName + ".");
        building.cleanUp();
    }

    /**
     * Methode qui deplace un personnage d'un batiment a un autre
     * @param character
     * @param startBuilding
     * @param destination
     * @throws InvalidActionException
     */
    public void moveCharacter(SimulatorCharacter character, SimulatorBuilding startBuilding, SimulatorBuilding destination) throws InvalidActionException {
        if (startBuilding == null || destination == null) {
            throw new InvalidActionException("Le personnage n'est pas dans le batiment, ne peux etre deplace.");
        }
        if (startBuilding == destination) {
            throw new InvalidActionException("Le personnage est deja dans ce batiment.");
        }
        if (!startBuilding.contains(character)) {
            throw new InvalidActionException(character.getName() + " n'est pas dans le batiment de depart.");
        }

        if (!destination.welcomeCharacter(character)) {
            throw new InvalidActionException("Le batiment ne peut pas accueillir " + character.getName());
        }
        startBuilding.removeCharacter(character);
        System.out.println(character.getName() + " a ete deplace");
    }

    /**
     * Methode qui fait dormir un personnage
     * @param buildings
     * @param scanner
     * @return
     * @throws InvalidActionException
     */
    private SimulatorBuilding chooseBuilding(ArrayList<SimulatorBuilding> buildings, Scanner scanner) throws InvalidActionException {
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println(i + ". " + buildings.get(i).getClass().getSimpleName());
        }
        int index = scanner.nextInt();

        if (index < 0 || index >= buildings.size()) {
            throw new InvalidActionException("Batiment invalide.");
        }

        return buildings.get(index);
    }

    /**
     * Méthode qui fait faire jouer le joueur
     * @param buildings
     * @param scanner
     */
    public void play(ArrayList<SimulatorBuilding> buildings, Scanner scanner) {
        play(buildings, scanner, 3);
    }

    public void play(ArrayList<SimulatorBuilding> buildings, Scanner scanner, int actionsPerTurn) {
        ArrayList<SimulatorCharacter> characters = new ArrayList<>();
        for (SimulatorBuilding building : buildings) {
            for (SimulatorCharacter character : building.getPresentCharacters()) {
                if (!characters.contains(character)) {
                    characters.add(character);
                }
            }
        }
        play(buildings, scanner, actionsPerTurn, characters, null);
    }

    /**
     * Methode qui fait jouer le joueur
     * @param buildings
     * @param scanner
     * @param actionsPerTurn
     * @param characters
     * @param colony
     */
    public void play(ArrayList<SimulatorBuilding> buildings, Scanner scanner, int actionsPerTurn,
                     ArrayList<SimulatorCharacter> characters, Colony colony) {
        int nbAction = actionsPerTurn;

        while (nbAction > 0) {
            System.out.println("\n--- Menu du Père Noël (" + nbAction + " action(s) restante(s)) ---");
            System.out.println("1. Consulter les informations du village");
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Déplacer un personnage");
            System.out.println("0. Terminer le tour");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1: {
                        informationMenu(buildings, characters, colony, scanner);
                        break;
                    }
                    case 2: {
                        SimulatorBuilding b = chooseBuilding(buildings, scanner);
                        askCleanService(b);
                        nbAction--;
                        break;
                    }
                    case 3: {
                        // Batiment de depart
                        SimulatorBuilding start = chooseBuilding(buildings, scanner);
                        if (start.getCurrentCapacity() == 0) {
                            throw new InvalidActionException("Ce batiment est vide, personne a deplacer.");
                        }

                        // on choisit le perso
                        ArrayList<SimulatorCharacter>presents = start.getPresentCharacters();
                        for (int i = 0; i < start.getCurrentCapacity(); i++) {
                            System.out.println(i + ". " + presents.get(i).getName());
                        }
                        int charIndex = scanner.nextInt();
                        if (charIndex < 0 || charIndex >= start.getCurrentCapacity()) {
                            throw new InvalidActionException("Personnage invalide.");
                        }
                        SimulatorCharacter character = presents.get(charIndex);

                        // destination
                        SimulatorBuilding destination = chooseBuilding(buildings, scanner);

                        moveCharacter(character, start, destination);
                        nbAction--;
                        break;
                    }
                    case 0:
                        nbAction = 0;
                        break;
                    default:
                        throw new InvalidActionException("Action invalide.");
                }
            } catch (InvalidActionException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Erreur : Entrez un nombre.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Methode qui affiche les informations du village
     * @param buildings
     * @param characters
     * @param colony
     * @param scanner
     * @return
     * @throws InvalidActionException
     */
    private boolean informationMenu(ArrayList<SimulatorBuilding> buildings,
                                    ArrayList<SimulatorCharacter> characters,
                                    Colony colony, Scanner scanner) throws InvalidActionException {
        while (true) {
            System.out.println("\n--- Informations du village ---");
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Consulter un personnage");
            System.out.println("3. Consulter la colonie de loups-garous");
            System.out.println("0. Retour au menu du Père Noël");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    examineBat(chooseBuilding(buildings, scanner));
                    return true;
                case 2:
                    showCharacterInformation(characters, scanner);
                    return true;
                case 3:
                    System.out.println(colony);
                    if (!colony.getLoneWerewolves().isEmpty()) {
                        System.out.println("Loups-garous solitaires :");
                        for (Werewolf werewolf : colony.getLoneWerewolves()) {
                            System.out.println(werewolf);
                        }
                    }
                    return true;
                case 0:
                    return false;
                default:
                    throw new InvalidActionException("Choix d'information invalide.");
            }
        }
    }

    /**
     * Methode qui affiche les informations d'un personnage
     * @param characters
     * @param scanner
     * @throws InvalidActionException
     */
    private void showCharacterInformation(ArrayList<SimulatorCharacter> characters, Scanner scanner)
            throws InvalidActionException {
        if (characters.isEmpty()) {
            throw new InvalidActionException("Aucun personnage n'est disponible.");
        }
        for (int i = 0; i < characters.size(); i++) {
            SimulatorCharacter character = characters.get(i);
            System.out.println(i + ". " + character.getName() + " (" + character.getRace() + ")");
        }

        int index = scanner.nextInt();
        if (index < 0 || index >= characters.size()) {
            throw new InvalidActionException("Personnage invalide.");
        }

        SimulatorCharacter character = characters.get(index);
        character.characterInfo();
        System.out.println("Âge : " + character.getAge()
                + " | Genre : " + character.getGender()
                + " | Bâtiment : " + (character.getCurrentBuilding() == null
                ? "aucun" : character.getCurrentBuilding().getClass().getSimpleName()));
        if (character instanceof Werewolf werewolf) {
            System.out.println(werewolf);
        }
    }
}
