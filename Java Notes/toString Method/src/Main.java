class Frog{
    private int id;
    private String name;
    public Frog(int id, String name){
        this.id = id;
        this.name = name;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder("");
        sb.append(id).append(": ").append(name);
        return sb.toString();
    }

}
public class Main {
    public static void main(String[] args) {
        Frog frog1 = new Frog(3, "Freddy");
        Frog frog2 = new Frog(5, "Roger");
        System.out.println(frog1.toString());
        System.out.println(frog2.toString());
    }
}