package q1;

public class SMSDecorator extends NotifierDecorator {

    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        // TODO:
        // 1. Call parent behavior
        public void sendNotification(Notifier notifier, String message) {
            notifier.send(message);
        }
        // 2. Add SMS sending functionality
        public void sendSMS(String message) {
            System.out.println("Sending SMS: " + message);
        }
    }
    }
}
