package Characters.Creatures.Werewolves;

public class AlphaCouple{
    private Werewolf male;
    private Werewolf female;

    public AlphaCouple(Werewolf male, Werewolf female){
        this.male = male;
        this.female = female;
    }

    public Werewolf getMale(){
        return male;
    }

    public Werewolf getFemale(){
        return female;
    }

    public void setMale(Werewolf male){
        this.male = male;
    }

    public void setFemale(Werewolf female){
        this.female = female;
    }
}