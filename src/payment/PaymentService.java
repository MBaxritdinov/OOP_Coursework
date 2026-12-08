package payment;

public interface PaymentService {
    String getMethodName();

    boolean processPayment(double amount);
}
