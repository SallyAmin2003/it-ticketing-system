import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RequestQueue queue = new RequestQueue();
        Scanner scanner = new Scanner(System.in);
        int idCounter = 1;

        while (true) {
            System.out.println("\n==== IT Ticketing System ====");
            System.out.println("1. Add Request");
            System.out.println("2. Process Next Request");
            System.out.println("3. View All Requests");
            System.out.println("4. Search Request by ID");
            System.out.println("5. Change Priority of Request");
            System.out.println("6. Delete Request by ID");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Add New Request ---");
                    System.out.println("Select job type:");
                    System.out.println("1. Security Issue (Priority 1)");
                    System.out.println("2. Network Issue (Priority 2)");
                    System.out.println("3. Software Installation (Priority 3)");
                    System.out.println("4. New Computer Configuration (Priority 4)");
                    int jobType = scanner.nextInt();
                    scanner.nextLine();

                    int priority;
                    String jobDesc;
                    switch (jobType) {
                        case 1: priority = 1; jobDesc = "Security Issue"; break;
                        case 2: priority = 2; jobDesc = "Network Issue"; break;
                        case 3: priority = 3; jobDesc = "Software Installation"; break;
                        case 4: priority = 4; jobDesc = "New Computer Configuration"; break;
                        default: priority = 5; jobDesc = "General"; break;
                    }

                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter creator name: ");
                    String creator = scanner.nextLine();

                    Request newRequest = new Request(idCounter++, jobDesc + ": " + description, priority, creator);
                    queue.addRequest(newRequest);
                    System.out.println("Request added successfully.");
                    break;

                case 2:
                    System.out.println("\n--- Process Next Request ---");
                    Request next = queue.getNextRequest();
                    if (next != null) {
                        System.out.println("Processing: " + next);
                    } else {
                        System.out.println("No pending requests.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- All Requests ---");
                    queue.printRequests();
                    break;

                case 4:
                    System.out.print("Enter request ID to search: ");
                    int searchId = scanner.nextInt();
                    Request found = queue.searchById(searchId);
                    if (found != null) {
                        System.out.println("Request found: " + found);
                    } else {
                        System.out.println("Request not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter request ID to update priority: ");
                    int updateId = scanner.nextInt();
                    System.out.print("Enter new priority (1-5): ");
                    int newPrio = scanner.nextInt();
                    if (queue.updatePriority(updateId, newPrio)) {
                        System.out.println("Priority updated.");
                    } else {
                        System.out.println("Request not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter request ID to delete: ");
                    int deleteId = scanner.nextInt();
                    if (queue.deleteById(deleteId)) {
                        System.out.println("Request deleted.");
                    } else {
                        System.out.println("Request not found.");
                    }
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}

