public class Main {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("");
        sb.append("My name is Winston");
        sb.append(" ");
        sb.append("I am a CS Student");

        StringBuilder test = new StringBuilder("");
        test.append("My name is Winston").append(" ").append("I am a CS student");

        System.out.println(sb.toString()); // will get the text of the object from the StringBuilder
        System.out.println(test.toString());


        // FORMATTING STRINGS
        System.out.println("Here is some text.\tThat was a tab\nThat was a new line");
        System.out.printf("First number is: %10d and second number is: %d" , 3, 5);
    }
}