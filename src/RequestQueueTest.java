// Simple test to validate request ordering and functions
public class RequestQueueTest {
    public static void main(String[] args) {
        RequestQueue queue = new RequestQueue();

        queue.addRequest(new Request(1, "Reset password", 1, "Alice"));
        queue.addRequest(new Request(2, "Fix WiFi", 2, "Bob"));
        queue.addRequest(new Request(3, "Install Chrome", 3, "Carol"));

        System.out.println("Initial queue:");
        queue.printRequests();

        System.out.println("\nProcessing top request:");
        System.out.println(queue.getNextRequest());

        System.out.println("\nRemaining queue:");
        queue.printRequests();
    }
}


