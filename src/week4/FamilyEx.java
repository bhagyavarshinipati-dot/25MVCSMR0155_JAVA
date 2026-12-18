package week4;

class GrandMother{
    void chubby(){
        System.out.println("Chubbiness");
    }
}

class Mother extends GrandMother{

}

class Varshini extends Mother{
    void chubby(){
        System.out.println("More Chubbiness");
    }
}
public class FamilyEx {
    public static void main(String[] args) {

        Varshini obj=new Varshini();
        obj.chubby();

    }
}
