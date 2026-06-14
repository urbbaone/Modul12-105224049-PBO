package payment;

public class OVOPayment implements RefundablePaymentMethod {
    private String phoneNumber;

    public OVOPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[OVO API] Memproses pembayaran OVO " + phoneNumber
            + " sebesar Rp" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("[OVO API] Refund Rp" + amount
            + " ke OVO " + phoneNumber);
    }
}
