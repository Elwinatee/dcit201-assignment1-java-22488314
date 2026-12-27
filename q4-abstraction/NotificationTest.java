// Name: Elwina Gmah | Student ID: 22488314 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Reminder: DCIT 201 Assignment 1 is due soon. Please check that your GitHub repo is public, has at least five commits, and that you upload the ZIP file to Sakai.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("elwina@st.ug.edu.gh", "Welcome to DCIT 201 Programming I."));
        service.add(new PushNotification("tok_9876543210", "Assignment 1 instructions have been posted."));
        service.add(new EmailNotification("wrong-email.com", "This message should not go through."));

        double totalCost = service.sendAll();
        System.out.println("Total Cost: GHS " + String.format("%.2f", totalCost));
        System.out.println();

        service.scheduleAll("2026-10-15 08:00 AM");
    }
}

