import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Notification> notifications = new ArrayList<>();

        notifications.add(new Notification(
                "1",
                "Placement",
                "CSX Corporation hiring",
                "2026-04-22 17:51:18"
        ));

        notifications.add(new Notification(
                "2",
                "Exam",
                "Java Assessment Tomorrow",
                "2026-06-06 09:00:00"
        ));

        Scanner sc = new Scanner(System.in);

        // Display All Notifications
        System.out.println("All Notifications:\n");

        for (Notification n : notifications) {
            System.out.println("ID: " + n.getId());
            System.out.println("Type: " + n.getType());
            System.out.println("Message: " + n.getMessage());
            System.out.println("Timestamp: " + n.getTimestamp());
            System.out.println("----------------------");
        }

        // Search by ID
        System.out.print("\nEnter Notification ID to Search: ");
        String searchId = sc.nextLine();

        boolean found = false;

        for (Notification n : notifications) {
            if (n.getId().equals(searchId)) {

                System.out.println("\nNotification Found:");
                System.out.println("ID: " + n.getId());
                System.out.println("Type: " + n.getType());
                System.out.println("Message: " + n.getMessage());
                System.out.println("Timestamp: " + n.getTimestamp());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Notification Not Found!");
        }

        // Filter by Type
        System.out.print("\nEnter Notification Type to Filter: ");
        String searchType = sc.nextLine();

        System.out.println("\nFiltered Notifications:");

        boolean typeFound = false;

        for (Notification n : notifications) {
            if (n.getType().equalsIgnoreCase(searchType)) {

                System.out.println("ID: " + n.getId());
                System.out.println("Type: " + n.getType());
                System.out.println("Message: " + n.getMessage());
                System.out.println("Timestamp: " + n.getTimestamp());
                System.out.println("----------------------");

                typeFound = true;
            }
        }

        if (!typeFound) {
            System.out.println("No Notifications Found!");
        }

        // STEP 6 - Add Notification
        System.out.println("\nAdd New Notification");

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Message: ");
        String message = sc.nextLine();

        System.out.print("Enter Timestamp: ");
        String timestamp = sc.nextLine();

        Notification newNotification =
                new Notification(id, type, message, timestamp);

        notifications.add(newNotification);

        System.out.println("\nNotification Added Successfully!");

        // Display Updated List
        System.out.println("\nUpdated Notifications:");

        for (Notification n : notifications) {
            System.out.println("ID: " + n.getId());
            System.out.println("Type: " + n.getType());
            System.out.println("Message: " + n.getMessage());
            System.out.println("Timestamp: " + n.getTimestamp());
            System.out.println("----------------------");
        }

        // STEP 7 - Delete Notification
        System.out.print("\nEnter Notification ID to Delete: ");
        String deleteId = sc.nextLine();

        boolean deleted = false;

        for (int i = 0; i < notifications.size(); i++) {

            if (notifications.get(i).getId().equals(deleteId)) {

                notifications.remove(i);
                deleted = true;
                break;
            }
        }

        if (deleted) {
            System.out.println("Notification Deleted Successfully!");
        } else {
            System.out.println("Notification Not Found!");
        }

        // Final List
        System.out.println("\nFinal Notifications:");

        for (Notification n : notifications) {
            System.out.println("ID: " + n.getId());
            System.out.println("Type: " + n.getType());
            System.out.println("Message: " + n.getMessage());
            System.out.println("Timestamp: " + n.getTimestamp());
            System.out.println("----------------------");
        }

        sc.close();
    }
}