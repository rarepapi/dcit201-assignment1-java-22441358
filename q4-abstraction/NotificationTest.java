// Name: Samuel Adriel Papa Nii Tettey | Student ID: 22441358 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "A".repeat(161)));
        service.add(new EmailNotification("ama@example.com", "Class starts at nine."));
        service.add(new PushNotification("tok_12345678", "Results are ready."));
        service.add(new SmsNotification("123", "Invalid number"));
        double total = service.sendAll();
        System.out.printf(java.util.Locale.US, "Total: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 09:00");
    }
}