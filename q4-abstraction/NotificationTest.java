// Name: Maron Kabukuor Amenyah
// Student ID: 22487509
// Question: 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, ".repeat(12); 

        service.add(new SmsNotification("0241234567", "Lab starts at 9am"));
        service.add(new SmsNotification("0551234567", longMessage));
        service.add(new SmsNotification("12345", "This number is invalid"));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment has been received by the department"));
        service.add(new PushNotification("tok_abc12345", "Results are out"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-15 09:00");
    }
}