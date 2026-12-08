package Building;

import Characters.SimulatorCharacter;

public abstract class SimulatorBuilding {
    private double area;
    private int maxCapacity;
    private Cleanliness cleanliness;
    private int currentCapacity;
    private SimulatorCharacter[] presentCharacters;

    public SimulatorBuilding(double area, int maxCapacity, Cleanliness cleanliness) {
        this.area = area;
        this.maxCapacity = maxCapacity;
        this.cleanliness = cleanliness;
        this.currentCapacity = 0;
        this.presentCharacters = new SimulatorCharacter[maxCapacity];
    }

    // --- GETTERS / SETTERS ---

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public Cleanliness getCleanliness() {
        return cleanliness;
    }

    public void setCleanliness(Cleanliness cleanliness) {
        this.cleanliness = cleanliness;
    }

    public int getCurrentCapacity() {
        return currentCapacity;
    }

    public SimulatorCharacter[] getPresentCharacters() {
        return presentCharacters;
    }

    // --- METHODES ---

    /**
     * Méthode qui vérifie si le personnage peut etre accepté dans les différents bâtiments
     * @param character
     * @return true ou false selon les bâtiments
     */
    public abstract boolean canAccept(SimulatorCharacter character);

    /**
     * Indique si un bâtiment est fermé (interieur) ou ouvert (exterieur)
     * @return true;
     */
    public boolean isIndoor() {
        return true;
    }

    /**
     * Méthode qui fait ajouter des personnages dans les bâtiments
     * @param character
     * @return true ou false selon les cas
     */
    public boolean welcomeCharacter(SimulatorCharacter character) {
        if (currentCapacity >= maxCapacity) {
            System.out.println("Le batiment est plein ! " + character.getName() + " ne peut pas entrer");
            return false;
        }
        if (!canAccept(character)) {
            throw new InvalidWelcomeCharacterException(character.getName() + " n'est pas accepte pour entrer");
        }
        presentCharacters[currentCapacity] = character;
        currentCapacity++;
        character.setCurrentBuilding(this);
        return true;
    }

    /**
     * Méthode qui retire les personnages des bâtiments
     * @param character
     */
    public void removeCharacter(SimulatorCharacter character) {
        if (this.getCurrentCapacity() != 0) {
            for (int i = 0; i < currentCapacity; i++) {
                if (presentCharacters[i] == character) {
                    // On décale les suivants d'une case vers la gauche
                    for (int j = i; j < currentCapacity - 1; j++) {
                        presentCharacters[j] = presentCharacters[j + 1];
                    }
                    presentCharacters[currentCapacity - 1] = null;
                    currentCapacity--;
                    if (character.getCurrentBuilding() == this) {
                        character.setCurrentBuilding(null);
                    }
                    return;
                }
            }
            throw new InvalidRemoveCharacterException("Le personnage n'est pas dans le batiment ou a deja ete retire.");
        } else {
            throw new InvalidRemoveCharacterException("Le batiment ne comprend aucun personnage.");
        }
    }

    /**
     * Méthode qui affiche les personnages actuel dans le bâtiment avec leurs informations
     * @return String
     */
    public String showActualCharactersInBuildingAndBuildingInfo() {
        StringBuilder result = new StringBuilder("Caracteristique du batiment : " + area + " m², "
                + currentCapacity + " personne(s) sur " + maxCapacity
                + ", propreté : " + cleanliness + "\n");
        for (int i = 0; i < currentCapacity; i++) {
            SimulatorCharacter c = presentCharacters[i];
            result.append(" - ")
                    .append(c.getName())
                    .append(" (").append(c.getRace())
                    .append("), magie : ")
                    .append(c.getMagic())
                    .append(" | faim : ")
                    .append(c.getHungerMeter())
                    .append(" | Fatigué : ")
                    .append(c.isTirednessMeter() ? "Oui" : "Non")
                    .append("\n");
        }
        return result.toString();
    }

    /**
     * Méthode qui vérifie si le bâtiment peut etre nettoyé ou non
     * @return
     */
    public boolean canBeCleanUp() {
        return cleanliness == Cleanliness.MAUVAIS && currentCapacity == 0;
    }

    public void cleanUp() {
        if (!canBeCleanUp()) {
            throw new InvalidCleanException("Impossible, le batiment est deja propre.");
        }
        cleanliness = Cleanliness.BON;
        System.out.println("Le bâtiment a ete nettoyé.");
    }

    /**
     * Méthode qui verifie si un personnage se trouve bien dans le bâtiment
     * @param character
     * @return true ou false
     */
    public boolean contains(SimulatorCharacter character) {
        for (int i = 0; i < getCurrentCapacity(); i++) {
            if (presentCharacters[i] == character) {
                return true;
            }
        }
        return false;
    }

    /**
     * Méthode qui fait rentrer de force les lycanthropes
     * @param character
     * @return
     */
    public boolean forceEnter(SimulatorCharacter character) {
        if (character == null || currentCapacity >= maxCapacity) {
            return false;
        }
        presentCharacters[currentCapacity] = character;
        currentCapacity++;
        character.setCurrentBuilding(this);
        return true;
    }
}