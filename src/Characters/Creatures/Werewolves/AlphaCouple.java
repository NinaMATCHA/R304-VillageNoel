public class AlphaCouple{
    private Werewolf male;
    private Werewolf female;

    public Couple(Werewolf male, Werewolf female){
        this.male = male;
        this.female = female;
    }

    public getMale(){
        return male;
    }

    public getFemale(){
        return female;
    }

    public setMale(Werewolf male){
        this.male = male;
    }
}