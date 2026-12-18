package Basics;

public class Example1 {
    public static void main(String[] args) {
        Baby obj = new Baby();
        obj.age=0;
        obj.name="bhagya";
        System.out.println(obj.age);
        System.out.println(obj.name);

        obj.cry();
        obj.walk();
    }
}

class Baby{
    int age;
    String name;

    void cry(){
        System.out.println("baby is crying");
    }
    void walk(){
        System.out.println("Baby is walking");
    }
}

