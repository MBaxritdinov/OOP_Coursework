package payment;

public class CashPayment implements PaymentService {

    @Override
    public String getMethodName() {
        return "Cash";
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.printf("Please pay $%.2f in cash when you collect your order.%n", amount);
        System.out.println("Cash payment recorded.");
        return true;
    }
}
