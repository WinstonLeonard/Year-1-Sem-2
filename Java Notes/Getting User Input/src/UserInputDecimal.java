import java.util.Scanner;
public class UserInputDecimal{
    public static void main(String[] args) {

        //Creates the scanner object
        Scanner input = new Scanner(System.in);

        //Output the prompt
        System.out.println("Enter a decimal: ");

        //Wait for the user to enter something
        float value = input.nextFloat();

        //Tell them what they entered
        System.out.println("You entered: " + value);
    }
}