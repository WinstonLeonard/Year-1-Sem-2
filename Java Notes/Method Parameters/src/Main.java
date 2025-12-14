class Robot{
    void speak(String text){
        System.out.println("Hello, the robot name is " + text);
    }

    void move(String direction, int distance){
        System.out.println("Robot will move towards "+ " for " + distance +" metres long");
    }
}

public class Main {
    public static void main(String[] args) {
        Robot sam = new Robot();
        sam.speak("Sam");

        sam.move("West", 10);
    }
}