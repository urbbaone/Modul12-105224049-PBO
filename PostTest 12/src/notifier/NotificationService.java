package notifier;

public class NotificationService {
    private final EmailNotifier emailNotifier;
    private final SMSNotifier smsNotifier;
    private final WhatsAppNotifier waNotifier;

    public NotificationService(EmailNotifier emailNotifier, SMSNotifier smsNotifier, WhatsAppNotifier waNotifier) {
        this.emailNotifier = emailNotifier;
        this.smsNotifier = smsNotifier;
        this.waNotifier = waNotifier;
    }

    public void sendOrderConfirmation(String email, String phone, String orderId) {
        emailNotifier.sendEmail(email, "Konfirmasi Pesanan",
            "Pesanan " + orderId + " telah diterima.");
        smsNotifier.sendSMS(phone, "Pesanan " + orderId + " dikonfirmasi.");
        waNotifier.sendWhatsApp(phone, "Halo! Pesanan " + orderId + " sedang diproses.");
    }

    public void sendShippingReceipt(String email, String phone, String orderId, String receiptNumber) {
        emailNotifier.sendEmail(email, "Resi Pengiriman",
            "Resi " + receiptNumber + " untuk pesanan " + orderId);
        smsNotifier.sendSMS(phone, "Resi: " + receiptNumber + " (" + orderId + ")");
    }
}
