package payment;

public class TransferBank implements RefundablePaymentMethod {
    private String accountNumber;
    private String bankName;

    public TransferBank(String accountNumber, String bankName) {
        this.accountNumber = accountNumber;
        this.bankName = bankName;
    }

    @Override
    public void pay(double amount) {
        System.out.println("[TransferBank API] Transfer Rp" + amount
            + " ke " + bankName + " " + accountNumber);
    }

    @Override
    public void refund(double amount) {
        System.out.println("[TransferBank API] Refund Rp" + amount
            + " ke " + bankName + " " + accountNumber);
    }
}
