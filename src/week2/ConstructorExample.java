package week2;

class Bank {
    int amount; //1000

    void deposite(int amount) {
        this.amount = amount;
    }

    void checkbalance() {
        System.out.println(amount);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposite(1000);
        obj.checkbalance();

    }
}
