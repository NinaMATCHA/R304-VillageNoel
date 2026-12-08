package Characters.Creatures.Werewolves;

public class Howl {
    // TODO : Integrer un systeme de Obsever pour que les hurlements soient entendus
    // TODO : Integrer les reponses et les comportements que les hurlements peuvent engendrer
    Werewolf howler;
    enum HowlType {
        PACK,
        DOMINANT,
        SUBMISSIVE,
        AGGRESSIVE,
    }
    HowlType type;

    public Howl(Werewolf howler, HowlType type) {
        this.howler = howler;
        this.type = type;
    }

    public Werewolf getHowler() {
        return howler;
    }

    public String toString() {
        return "Hurlement de " + howler.getName() + " de type " + type;
    }
}