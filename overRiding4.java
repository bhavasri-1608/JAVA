class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}
class EmailNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}
class SMSNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}
class PushNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}
public class overRiding4 {
    static void send(Notification n) {
        n.sendNotification("Your order has been confirmed");
    }
    public static void main(String[] args) {
        Notification n;
        n = new EmailNotification();
        send(n);
        n = new SMSNotification();
        send(n);
        n = new PushNotification();
        send(n);
    }
}
