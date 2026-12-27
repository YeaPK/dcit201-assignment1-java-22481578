// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 4: Abstraction (Student Notification Service) - test program

public class NotificationTest {

    public static void main(String[] args) {
        // repeat(161) builds a message of exactly 161 characters, so it needs 2 SMS parts
        String longMessage = "A".repeat(161);

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab moved to 2pm"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is invalid"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been received by the department"));
        service.add(new EmailNotification("ama.ug.edu.gh", "This address has no @"));
        service.add(new PushNotification("tok_abc12345", "Results are out"));
        service.add(new PushNotification("tok_abc", "This token is too short"));

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}
