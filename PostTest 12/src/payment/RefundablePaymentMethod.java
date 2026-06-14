package payment;

public interface RefundablePaymentMethod extends PaymentMethod {
    void refund(double amount);
}
