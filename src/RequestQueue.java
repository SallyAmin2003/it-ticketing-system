// Custom priority queue using a linked list (no Java collections)
public class RequestQueue {
    private RequestNode head;

    // Add request by priority
    public void addRequest(Request request) {
        RequestNode newNode = new RequestNode(request);

        if (head == null || request.priority < head.data.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            RequestNode current = head;
            while (current.next != null && current.next.data.priority <= request.priority) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    // Remove and return the top priority request
    public Request getNextRequest() {
        if (head == null) return null;
        RequestNode temp = head;
        head = head.next;
        temp.data.status = "Closed";
        temp.data.owner = "IT Staff";
        return temp.data;
    }

    // Print all requests
    public void printRequests() {
        if (head == null) {
            System.out.println("No open requests.");
            return;
        }
        RequestNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Search request by ID
    public Request searchById(int id) {
        RequestNode current = head;
        while (current != null) {
            if (current.data.id == id) return current.data;
            current = current.next;
        }
        return null;
    }

    // Delete a request by ID
    public boolean deleteById(int id) {
        if (head == null) return false;
        if (head.data.id == id) {
            head = head.next;
            return true;
        }
        RequestNode current = head;
        while (current.next != null) {
            if (current.next.data.id == id) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Update priority of a request
    public boolean updatePriority(int id, int newPriority) {
        Request req = searchById(id);
        if (req == null) return false;
        deleteById(id);
        req.priority = newPriority;
        addRequest(req);
        return true;
    }

    public boolean isEmpty() {
        return head == null;
    }
}


