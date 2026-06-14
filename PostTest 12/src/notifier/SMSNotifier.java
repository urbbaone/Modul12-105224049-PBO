package notifier;

public interface SMSNotifier {
    void sendSMS(String phoneNumber, String message);
}
