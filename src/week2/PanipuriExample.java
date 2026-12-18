package week2;
class ChatBander{
    ChatBander(){
        System.out.println("constructor is valid");
    }
    int puri1;
    int katlet;

    void katletMaking(){
        System.out.println(puri1);
    }
    void puriMaking(){
        System.out.println(katlet);
    }
}
public class PanipuriExample {
    public static void main(String[] args) {
        ChatBander obj=new ChatBander();
        obj.puri1=10;
        obj.katlet=40;

        obj.katletMaking();
        obj.puriMaking();

    }
}
