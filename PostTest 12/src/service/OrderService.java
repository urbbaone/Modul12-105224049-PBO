package service;

import payment.PaymentMethod;
import payment.PaymentProcessor;
import notifier.NotificationService;
import model.Order;

public class OrderService {
    private final PaymentProcessor paymentProcessor;
    private final NotificationService notificationService;

    public OrderService(PaymentProcessor paymentProcessor, NotificationService notificationService) {
        this.paymentProcessor = paymentProcessor;
        this.notificationService = notificationService;
    }

    public void checkout(Order order, PaymentMethod paymentMethod, String email, String phone) {
        System.out.println("\n=== MEMPROSES PESANAN " + order.getId() + " ===");

        paymentProcessor.process(paymentMethod, order.getAmount());

        order.setStatus("PAID");
        System.out.println("[OrderService] Status pesanan: " + order.getStatus());

        notificationService.sendOrderConfirmation(email, phone, order.getId());

        System.out.println("=== PESANAN SELESAI ===\n");
    }

    public void ship(Order order, String receiptNumber, String email, String phone) {
        order.setStatus("SHIPPED");
        System.out.println("[OrderService] Pesanan " + order.getId()
            + " dikirim. Resi: " + receiptNumber);

        notificationService.sendShippingReceipt(email, phone, order.getId(), receiptNumber);
    }
}
