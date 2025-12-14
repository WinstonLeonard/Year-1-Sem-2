public class IterateThrough {
    public static void main(String[] args) {
        int[] numbers = {5,6,7};
        for(int i=0; i<numbers.length; i=i+1){
            System.out.println(numbers[i]);
        }
        String[] fruits = {"apple", "banana", "orange"};

        for(String i: fruits){
            System.out.println(i);
        }
    }
}
