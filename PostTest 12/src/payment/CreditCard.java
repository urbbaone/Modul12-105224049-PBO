package payment;

public class CreditCard implements RefundablePaymentMethod {
    private String cardNumber;
    private String cardHolder;

    public CreditCard(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[CreditCard API] Memproses pembayaran kartu kredit " + cardHolder
            + " sebesar Rp" + amount + " - nomor: " + cardNumber);
    }

    @Override
    public void refund(double amount) {
        System.out.println("[CreditCard API] Refund Rp" + amount
            + " ke kartu kredit " + cardHolder);
    }
}
