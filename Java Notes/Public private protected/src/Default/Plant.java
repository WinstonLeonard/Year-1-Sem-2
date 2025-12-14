package Default;

public class Plant {
    public String name; //No errors but bad practice
    private String type = "plant";

    protected String size = "medium";
    int height = 7;

    public final static int ID = 8; //Acceptable Practice because it's final

    public Plant(){
        this.name = "Freddy";
    }
}
