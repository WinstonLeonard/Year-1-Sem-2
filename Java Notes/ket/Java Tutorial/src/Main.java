
public class Main {

    public static void main(String[] args) {
        Human human1 = new Human(); //human object
        Human human2 = new Human(); //human object
        human1.name = "Catherine Kang";
        human2.name = "Winston Leonard Prayonggo";

        String human1Name = human1.getName();
        human1.speak();
        System.out.println(human1Name);
    }

}