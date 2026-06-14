package payment;

public class GiftVoucher implements PaymentMethod {
    private String voucherCode;

    public GiftVoucher(String voucherCode) {
        this.voucherCode = voucherCode;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Voucher API] Membayar Rp" + amount
            + " menggunakan voucher " + voucherCode);
    }
}
