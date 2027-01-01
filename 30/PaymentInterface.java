interface Payment {
    void pay(double amount);
}

class CreditCard implements Payment {
    public void pay(double amount) {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class MobileBanking implements Payment {
    public void pay(double amount) {
        System.out.println("Mobile Banking Payment: " + amount);
    }
}

public class PaymentInterface {
    public static void main(String[] args) {
        Payment p;

        p = new CreditCard();
        p.pay(1000);

        p = new MobileBanking();
        p.pay(500);
    }
}