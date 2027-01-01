class Payment {
    void pay() {
        System.out.println("Payment");
    }
}

class Cash extends Payment {
    void pay() {
        System.out.println("Cash Payment");
    }
}

class Card extends Payment {
    void pay() {
        System.out.println("Card Payment");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment p;

        p = new Cash();
        p.pay();

        p = new Card();
        p.pay();
    }
}