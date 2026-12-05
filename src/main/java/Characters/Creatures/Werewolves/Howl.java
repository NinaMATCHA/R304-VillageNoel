package Characters.Creatures.Werewolves;

public class Howl {
    Werewolf howler;
    enum HowlType {
        LONELY,
        PACK,
        ALPHA
    }
    HowlType type;

    public Howl(Werewolf howler, HowlType type) {
        this.howler = howler;
        this.type = type;
    }

    public String toString() {
        return "Hurlement de " + howler.getName() + " de type " + type;
    }
}