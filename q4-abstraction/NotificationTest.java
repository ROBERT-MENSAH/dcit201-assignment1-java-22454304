// Name: Robert Mensah | ID: 22454304 | Q4

import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Class at 10 am"));
        service.add(new EmailNotification("student@ug.edu.gh", "Assignment deadline"));
        service.add(new PushNotification("tok_device123", "New notice"));
        service.add(new SmsNotification("123", "Invalid phone"));
        service.add(new SmsNotification("0209876543",
                "A".repeat(170) + " reminder"));

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-20 09:00");
    }
}
