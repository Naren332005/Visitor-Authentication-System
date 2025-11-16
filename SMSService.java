public class SMSService {

    public void sendAlert(String phone, String message) {
        System.out.println("\n--- SMS ALERT ---");
        System.out.println("To: " + phone);
        System.out.println("Message: " + message);
        System.out.println("-----------------\n");
    }
}
