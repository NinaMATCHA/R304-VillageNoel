import Building.SimulatorBuilding;
import Building.Cleanliness;
import Characters.SimulatorCharacter;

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
        int nbAction = actionsPerTurn;

        while (nbAction > 0) {
            System.out.println("\n--- Menu du Père Noël (" + nbAction + " action(s) restante(s)) ---");
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Déplacer un personnage");
            System.out.println("0. Terminer le tour");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1: {
                        SimulatorBuilding b = chooseBuilding(buildings, scanner);
                        examineBat(b);
                        nbAction--;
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
}
