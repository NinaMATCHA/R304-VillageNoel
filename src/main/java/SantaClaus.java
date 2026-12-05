import Building.SimulatorBuilding;
import Characters.SimulatorCharacter;

import java.util.Scanner;

import java.util.InputMismatchException;

public class SantaClaus {

    public void examineBat(SimulatorBuilding Building) {
        // TODO : Examine un bâtiment et affiche ses caractéristiques de celui-ci avec les personnages
        System.out.println(Building.showActualCharactersInBuildingAndBuildingInfo());
    }

    public void askCleanService(SimulatorBuilding building) {
        // TODO : Demande l'entretient d'un bâtiment
        building.cleanUp();
    }

    public void moveCharacter(SimulatorCharacter character, SimulatorBuilding startBuilding, SimulatorBuilding destination) throws InvalidActionException {
        // TODO : Peut faire déplacer un personnage d'un bâtiment à un autre

        if (startBuilding == null || destination == null) {
            throw new InvalidActionException("Le personnage n'est pas dans le bâtiment, ne peux être déplacé.");
        }
        if (startBuilding == destination) {
            throw new InvalidActionException("Le personnage est déjà dans ce bâtiment.");
        }
        if (!startBuilding.contains(character)) {
            throw new InvalidActionException(character.getName() + " n'est pas dans le bâtiment de départ.");
        }

        if (!destination.welcomeCharacter(character)) {
            throw new InvalidActionException("Le bâtiment ne peut pas accueillir " + character.getName());
        }
        startBuilding.removeCharacter(character);
        System.out.println(character.getName() + " a été déplacé");
    }

    private SimulatorBuilding chooseBuilding(SimulatorBuilding[] buildings, Scanner scanner) throws InvalidActionException {
        for (int i = 0; i < buildings.length; i++) {
            System.out.println(i + ". " + buildings[i].getClass().getSimpleName());
        }
        int index = scanner.nextInt();

        if (index < 0 || index >= buildings.length) {
            throw new InvalidActionException("Bâtiment invalide.");
        }

        return buildings[index];
    }

    /**
     * Méthode qui fait faire jouer le joueur
     * @param buildings
     * @param scanner
     */
    public void play(SimulatorBuilding[] buildings, Scanner scanner) {
        int nbAction = 3;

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
                        // TODO : Choisit un bat puis l'examine avec examineBat()
                        SimulatorBuilding b = chooseBuilding(buildings, scanner);
                        examineBat(b);
                        nbAction--;
                        break;
                    }
                    case 2: {
                        // TODO : Choisit un bat puis demande à le nettoyer avec askCleanService()
                        SimulatorBuilding b = chooseBuilding(buildings, scanner);
                        askCleanService(b);
                        nbAction--;
                        break;
                    }
                    case 3: {
                        // TODO : deplacer le character, choisit deux bat avec move()
                        // Batiment de depart
                        SimulatorBuilding start = chooseBuilding(buildings, scanner);
                        if (start.getCurrentCapacity() == 0) {
                            throw new InvalidActionException("Ce bâtiment est vide, personne à deplacer.");
                        }

                        // on choisit le perso
                        SimulatorCharacter[] presents = start.getPresentCharacters();
                        for (int i = 0; i < start.getCurrentCapacity(); i++) {
                            System.out.println(i + ". " + presents[i].getName());
                        }
                        int charIndex = scanner.nextInt();
                        if (charIndex < 0 || charIndex >= start.getCurrentCapacity()) {
                            throw new InvalidActionException("Personnage invalide.");
                        }
                        SimulatorCharacter character = presents[charIndex];

                        // destination
                        SimulatorBuilding destination = chooseBuilding(buildings, scanner);

                        moveCharacter(character, start, destination);
                        nbAction--;
                        break;
                    }
                    case 0:
                        // TODO : Termine le tour du père noel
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
