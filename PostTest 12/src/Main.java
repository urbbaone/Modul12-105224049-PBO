import model.Order;
import payment.*;
import notifier.*;
import service.OrderService;

public class Main {
    public static void main(String[] args) {
        // --- Wiring dependency injection ---
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        NotificationService notificationService = new NotificationService(
            NotifierFactory.createEmailNotifier(),
            NotifierFactory.createSMSNotifier(),
            NotifierFactory.createWhatsAppNotifier()
        );
        OrderService orderService = new OrderService(paymentProcessor, notificationService);

        // --- Transaksi 1: Credit Card ---
        Order order1 = new Order("ORD-001", "CUST-001", 250000);
        orderService.checkout(order1,
            new CreditCard("1234-5678-9012-3456", "Wisnu Bimantoro"),
            "ciko@email.com", "08123456789");

        // --- Transaksi 2: OVO ---
        Order order2 = new Order("ORD-002", "CUST-002", 150000);
        orderService.checkout(order2,
            new OVOPayment("08123456789"),
            "tyoo@email.com", "08123456789");

        // --- Transaksi 3: Gift Voucher (tidak bisa refund) ---
        Order order3 = new Order("ORD-003", "CUST-003", 50000);
        orderService.checkout(order3,
            new GiftVoucher("VCH-2024-XYZ"),
            "ofra@email.com", "08129876543");

        // --- Pengiriman ---
        orderService.ship(order1, "RESI-001-A", "wsnu@email.com", "08123456789");

        // --- Refund kartu kredit ---
        paymentProcessor.refund(new CreditCard("1234-5678-9012-3456", "Wisnu Bimantoro"), 250000);
    }
}