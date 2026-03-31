package q1;

public class EmailDecorator extends NotifierDecorator {

    public EmailDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        // TODO:
        // 1. Call parent behavior
        public void sendNotification(Notifier notifier, String message) {
            notifier.send(message);
        }
        // 2. Add email sending functionality
        public void send(String message) {System.out.println("Sending Email: " + message);
        }

        }
    }
}
