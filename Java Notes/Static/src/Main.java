class Thing{
    public final static int LUCKYNUMBER = 7; //to create a constant
    public String name;
    public static String description;
    public int id;
    public static int counter = 0;
    public Thing(){
        counter = counter +1;
        id = counter;
    }


    public void showNameandID(){
        System.out.println("Name is: "+ name+ " and ID is: " + id );
    }
    public static void showInfo(){
        System.out.println(description);
    }
}

public class Main {
    public static void main(String[] args) {
        Thing.description  = "I am a thing";
        Thing thing1 = new Thing();
        Thing thing2 = new Thing();

        thing1.name = "Bob";
        thing2.name = "Sue";

        Thing.showInfo();
        thing1.showNameandID();
        thing2.showNameandID();

        System.out.println(Thing.counter);

        /*System.out.println(Thing.description);
        System.out.println(thing1.name);
        System.out.println(thing2.name);*/

    }
}