class Frog{
    private String name;
    private int age;
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}

public class Main {
    public static void main(String[] args) {
        Frog frog1 = new Frog();
        frog1.setName("Bebe"); //instead of doing frog1.name = "Bebe"
        frog1.setAge(3);       //instead of doing frog1.age = 3


        System.out.println(frog1.getName());
        System.out.println(frog1.getAge());
    }
}