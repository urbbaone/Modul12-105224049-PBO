package notifier;

public class EmailSystem implements EmailNotifier {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("[Email API] Mengirim email ke " + to
            + " - Subjek: " + subject);
    }
}
