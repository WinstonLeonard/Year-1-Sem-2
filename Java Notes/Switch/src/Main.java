import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a command");
        String text = input.nextLine();

        switch(text){
            case "start":
                System.out.println("input is start");
                break;

            case "stop":
                System.out.println("input is stop");
                break;

            default:
                System.out.println("Command not recognized");
        }

    }
}