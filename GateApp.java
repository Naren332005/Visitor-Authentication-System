import java.util.List;
import java.util.Scanner;

public class GateApp {

    static Scanner sc = new Scanner(System.in);
    static VisitorService service = new VisitorService();
    static SMSService sms = new SMSService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n====== VISITOR AUTH SYSTEM ======");
            System.out.println("1. Add Visitor");
            System.out.println("2. Search Visitor");
            System.out.println("3. View All Visitor Logs");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addVisitor(); break;
                case 2: searchVisitor(); break;
                case 3: viewLogs(); break;
                case 4: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void addVisitor() {
        System.out.print("Visitor Name: ");
        String vName = sc.nextLine();

        System.out.print("Student Name: ");
        String sName = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Purpose of Visit: ");
        String purpose = sc.nextLine();

        Visitor v = new Visitor(vName, sName, phone, purpose);

        if (service.addVisitor(v)) {
            System.out.println("Visitor Added Successfully!");

            sms.sendAlert(phone, "Your visitor " + vName + " has arrived at the gate.");
        } else {
            System.out.println("Failed to add visitor.");
        }
    }

    private static void searchVisitor() {
        System.out.print("Enter Visitor Name: ");
        String name = sc.nextLine();

        Visitor v = service.searchVisitorByName(name);

        if (v != null) {
            System.out.println("\nVisitor Found:\n" + v);
        } else {
            System.out.println("Visitor not found.");
        }
    }

    private static void viewLogs() {
        List<Visitor> logs = service.getAllVisitors();

        if (logs.isEmpty()) {
            System.out.println("No visitors recorded yet.");
            return;
        }

        System.out.println("\n------ Visitor Logs ------");
        for (Visitor v : logs) {
            System.out.println(v);
        }
        System.out.println("---------------------------");
    }
}
