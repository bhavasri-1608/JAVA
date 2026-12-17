import java.util.ArrayList;
class Notification {
    String recipient;
    String message;
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}
class EmailNotification extends Notification {
    String subject;
    boolean attachment;
    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }
    EmailNotification(EmailNotification obj) {
        this(obj.recipient, obj.message,
             obj.subject, obj.attachment);
    }
    void send() {
        System.out.println("\n--- EMAIL ---");
        System.out.println("To: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;
    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }
    SMSNotification(SMSNotification obj) {
        this(obj.recipient, obj.message,
             obj.phoneNumber, obj.characterLimit);
    }
    void send() {
        String smsMessage = message;
        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }
       System.out.println("\n--- SMS ---");
        System.out.println("To: " + phoneNumber);
        System.out.println("Message: " + smsMessage);
    }
}
class PushNotification extends Notification {
    String deviceID;
    String priority;
    PushNotification(String recipient, String message,
                     String deviceID, String priority) {
        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }
    PushNotification(PushNotification obj) {
        this(obj.recipient, obj.message,
             obj.deviceID, obj.priority);
    }
   void send() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        System.out.println("Recipient: " + recipient);
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}
public class notificationService {
    public static void main(String[] args) {
        ArrayList<Notification> notifications = new ArrayList<>();
        EmailNotification email = new EmailNotification(
            "Bhavii", "Your order is confirmed",
            "Order Confirmation", true
        );
        SMSNotification sms = new SMSNotification(
            "Bhavii", "Your order is confirmed",
            "9876543210", 15
        );
        PushNotification push = new PushNotification(
            "Bhavii", "Your order is confirmed",
            "DEVICE101", "High"
        );
        EmailNotification emailCopy =
            new EmailNotification(email);
        SMSNotification smsCopy =
            new SMSNotification(sms);
        PushNotification pushCopy =
            new PushNotification(push);
        notifications.add(emailCopy);
        notifications.add(smsCopy);
        notifications.add(pushCopy);
        for (Notification n : notifications) {
            if (n instanceof EmailNotification) {
                ((EmailNotification) n).send();
            }
            else if (n instanceof SMSNotification) {
                ((SMSNotification) n).send();
            }
            else if (n instanceof PushNotification) {
                ((PushNotification) n).send();
            }
        }
    }
}

