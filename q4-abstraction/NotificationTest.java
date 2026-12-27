// Name: Esther Donkor
// Student ID: 23437411
// Question: 4

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your payment has been received successfully. Thank you."
        );

        Notification email = new EmailNotification(
                "esther@example.com",
                "Welcome to our notification service."
        );

        Notification push = new PushNotification(
                "tok_123456789",
                "You have a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This message has an invalid phone number."
        );

        String longMessage = "This is a very long SMS message designed "
                + "to exceed one hundred and sixty characters. "
                + "It demonstrates how the notification system "
                + "calculates SMS charges for multiple message parts.";

        Notification longSms = new SmsNotification(
                "0559876543",
                longMessage
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("NOTIFICATION TEST");
        System.out.println("-----------------");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal notification cost: GHS %.2f%n",
                totalCost
        );

        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("-----------------------");

        service.scheduleAll("2026-12-25 10:00");
    }
}