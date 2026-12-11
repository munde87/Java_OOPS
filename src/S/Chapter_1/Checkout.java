interface Payment {
    void pay(double amount);
}

class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card.");
    }
}

public class Checkout {
    public static void main(String[] args) {
        Payment p1 = new UPIPayment();
        p1.pay(500.0);

        Payment p2 = new CardPayment();
        p2.pay(1200.0);
    }
}
