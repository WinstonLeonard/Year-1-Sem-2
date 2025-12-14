import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        //Creates the scanner object
        Scanner input = new Scanner(System.in);

        //Output the prompt
        System.out.println("Enter a line of text: ");

        //Wait for the user to enter a line of text
        String line = input.nextLine();

        //Tell them what they entered
        System.out.println("You Entered:" + line);
    }
}