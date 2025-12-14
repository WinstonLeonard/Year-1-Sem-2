import java.util.Scanner;
public class UserInputInteger{
    public static void main(String[] args) {

        //Creates the scanner object
        Scanner input = new Scanner(System.in);

        //Output the prompt
        System.out.println("Enter an integer: ");

        //Wait for the user to enter something
        int value = input.nextInt();

        //Tell them what they entered
        if(value ==10){
            System.out.println("Input is 10");
        } else{
            System.out.println("Input is not 10");
        }
    }
}