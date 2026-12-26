
public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "The faculty meeting starts at 10am in Room 201."));
        service.add(new EmailNotification("ama@ug.edu.gh",
                "Your results are ready."));
        service.add(new PushNotification("tok_abc123456789",
                "New notice posted."));

        // Invalid recipient
        service.add(new EmailNotification("not-an-email",
                "This should fail."));

        // SMS longer than 160 characters
        String longMessage = "This is a very long message that is definitely "
                + "more than one hundred and sixty characters long so that the "
                + "SMS cost calculation must charge for more than one part. "
                + "Please read it carefully.";
        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("=== sendAll ===");
        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);

        System.out.println("\n=== scheduleAll ===");
        service.scheduleAll("2026-12-01 09:00");
    }
}