package Basics;

public class Example2 {
    public static void main(String[] args) {
        Math obj = new Math();
        int result = obj.add(10,20);

        System.out.println(result);
        obj.add(10,20);

        Math1 obj1 = new Math1();
        int res = obj1.sub(30,10);

        System.out.println(res);
        obj1.sub(30,10);


    }
}
class Math{
    int add(int a, int b){
        return a+b;
    }

}
class Math1{
    int sub(int c, int d){

        return c-d;
    }
}