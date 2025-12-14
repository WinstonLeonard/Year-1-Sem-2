class Person{
    // Classes can contain 2 things
    // 1. Data (which represents the state of your object)
    // We call Instances (data or state). Example:
    String name;
    int age;

    // 2. Subroutines (methods)
    void speak(){ //name of method is speak, and it must start with lowercase
        System.out.println("Hello my name is " + name + " and my age is " + age);
                                                //methods can access instance
    }
    int calculateYearsToRetirement(){
        int yearsLeft = 65- age;

        return yearsLeft;
    }
    String getName(){
        return name;
    }
}

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person(); //declaring a variable of type "Person"
                                       //here we are creating a person object
        person1.name = "Winston";
        person1.age = 18;
        person1.speak();
        int yearsLeft = person1.calculateYearsToRetirement();
        System.out.println(yearsLeft);


        Person person2 = new Person();
        person2.name = "Queenly";
        person2.age = 13;
        person2.speak();

        //System.out.println(person1.name);
    }
}