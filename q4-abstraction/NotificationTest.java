
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        System.out.println("===== STUDENT NOTIFICATION SERVICE =====");

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your lecture starts at 8 AM."
        ));

        // SMS longer than 160 characters
        String longMessage = "A".repeat(170);

        service.add(new SmsNotification(
                "0559876543",
                longMessage
        ));

        // Invalid recipient
        service.add(new SmsNotification(
                "12345",
                "This message has an invalid recipient."
        ));

        // Valid email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your assignment submission was successful."
        ));

        // Valid push notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        ));

        // Send all notifications
        System.out.println("\n===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        // Schedule eligible notifications
        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-26 08:00");
    }
}
