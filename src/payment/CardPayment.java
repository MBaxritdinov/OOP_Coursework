package payment;

public class CardPayment implements PaymentService {

    @Override
    public String getMethodName() {
        return "Card";
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.printf("Charging $%.2f to your card...%n", amount);
        System.out.println("Card payment approved.");
        return true;
    }
}
