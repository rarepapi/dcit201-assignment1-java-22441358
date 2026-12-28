// Name: Samuel Adriel Papa Nii Tettey | Student ID: 22441358 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();
    public void add(Notification n) { notifications.add(n); }
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) total += n.getCost();
        }
        return total;
    }
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications)
            if (n.isValidRecipient() && n instanceof Schedulable schedulable)
                System.out.println(schedulable.schedule(dateTime));
    }
}    