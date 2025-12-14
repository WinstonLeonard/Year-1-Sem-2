class Machine{
    public Machine(){
        this("lol",0);
        System.out.println("Constructor Running");
    }
    public Machine(String text){
        System.out.println("Constructor 2 is Running");
    }
    public Machine(int num){
        System.out.println("Constructor 3 is Running");
    }
    public Machine(String text, int num){
        System.out.println("Constructor 4 is Running");
    }
}
public class Main {
    public static void main(String[] args) {
        //Machine machine1 =  new Machine();
        new Machine();
        //new Machine("lol");
        //new Machine(0);
        //new Machine("lol", 0);
    }
}