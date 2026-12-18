package week5;

class BhagyaDad{
    void laddu(){
        System.out.println("BhagyaDad Won");
    }
}

class Bhagya extends BhagyaDad{

    void laddu(){
        System.out.println("Bhagya Won");
    }
    void jumka(){
        System.out.println("Silver Jumka");
    }

}
public class RunTimePolymorphismEx {
    public static void main(String[] args) {

//        BhagyaDad obj = new BhagyaDad();
//        Bhagya obj1 = new Bhagya();

        BhagyaDad obj =new Bhagya();
        obj.laddu();
        Bhagya obj1= new Bhagya();
        obj1.jumka();




    }
}
/*
BhagyaDad obj = new Bhagya();
reference            actual object
 */
