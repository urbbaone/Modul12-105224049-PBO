package notifier;

public class SMSSystem implements SMSNotifier {
    @Override
    public void sendSMS(String phoneNumber, String message) {
        System.out.println("[SMS API] Mengirim SMS ke " + phoneNumber
            + " - Isi: " + message);
    }
}
