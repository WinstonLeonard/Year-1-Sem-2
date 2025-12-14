public class Main {
    public static void main(String[] args) {
        int value = 0;


        while(value<10) {
            System.out.println("Hello" + value);
            //value = value + 1;
            //or we could do:
            value++; // to increment value by 1

            //breaking loops
            if(value ==5){
                break;
            }
        }
    }
}

