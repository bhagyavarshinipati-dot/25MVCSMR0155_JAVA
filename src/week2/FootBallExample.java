package week2;
class FootBall{
    FootBall(){
        System.out.println("constructor is called");
    }
    int player;
    void kick(){
        System.out.println("Playing");
    }

}
public class FootBallExample {
    public static void main(String[] args) {
        FootBall obj=new FootBall();
        obj.kick();
    }
}
