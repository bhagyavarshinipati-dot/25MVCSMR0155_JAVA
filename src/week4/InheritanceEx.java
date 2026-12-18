package week4;

class Prasad{
    int height(){
        return 510;
    }

}
class  Bhagya extends Prasad{
    int height(){
        return 5;
    }

}
public class InheritanceEx {
    public static void main(String[] args) {
        Bhagya obj=new Bhagya();
        System.out.println(obj.height());
    }
}

/*
Inheritance
acquiring properties and methods from 1 class to another class

total 5

Single
Multi level
Hierarchal

java doesn't support Multiple and hybrid
*/