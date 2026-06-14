package notifier;
public interface EmailNotifier {
    void sendEmail(String to, String subject, String body);
}
