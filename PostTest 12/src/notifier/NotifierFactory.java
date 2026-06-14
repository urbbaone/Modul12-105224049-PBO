package notifier;

public class NotifierFactory {
    public static EmailNotifier createEmailNotifier() {
        return new EmailSystem();
    }

    public static SMSNotifier createSMSNotifier() {
        return new SMSSystem();
    }

    public static WhatsAppNotifier createWhatsAppNotifier() {
        return new WhatsAppSystem();
    }
}
