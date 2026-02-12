
class Payment {
    void pay() {
        System.out.println("PAYMENT SUCCESSFULL!!!!!!!!!!!!");
    }
}

class CreditCard extends Payment {
    void pay() {
        System.out.println(" CREDITCARD PAYMENT SUCCESSFULL!!!!!!!!!!!!");
    }
}

class UPI extends Payment {
    void pay() {
        System.out.println("UPI PAYMENT SUCCESSFULL!!!!!!!!!!!!");
    }
}

public class Demo {
    public static void main(String[] args) {
        Payment p;
        p = new CreditCard();
        p.pay();
        p = new UPI();
        p.pay();
    }
}
