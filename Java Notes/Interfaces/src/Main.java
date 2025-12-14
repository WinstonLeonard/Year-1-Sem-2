public class Main {
    public static void main(String[] args) {
        Machine mach1 = new Machine();
        mach1.start();
        mach1.test();
        Info info1= new Machine();


        Person person1 = new Person("Bob");
        person1.greet();
        Info info2 = person1;
        info2.showInfo();
            

        outputInfo(mach1);
        outputInfo(person1);
    }
    public static void outputInfo(Info info){
        info.showInfo();
    }
}