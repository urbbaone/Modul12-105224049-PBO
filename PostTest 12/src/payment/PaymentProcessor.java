package payment;

public class PaymentProcessor {
    public void process(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    public void refund(RefundablePaymentMethod method, double amount) {
        method.refund(amount);
    }
}
