package notifier;

public class WhatsAppSystem implements WhatsAppNotifier {
    @Override
    public void sendWhatsApp(String phoneNumber, String message) {
        System.out.println("[WhatsApp API] Mengirim WA ke " + phoneNumber
            + " - Isi: " + message);
    }
}
