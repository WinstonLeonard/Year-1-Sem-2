package Default;

public class Main {
    public static void main(String[] args) {
        Plant plant = new Plant();
        //plant.type   -> unable to do this because type is private

        System.out.println(plant.size); //works because in the same package as plant
    }
}