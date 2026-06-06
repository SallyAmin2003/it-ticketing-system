// Represents a single IT support request
public class Request {
    int id;
    String description;
    int priority; // 1 = highest
    String status;
    String creator;
    String owner;

    public Request(int id, String description, int priority, String creator) {
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.creator = creator;
        this.status = "Open";
        this.owner = "Unassigned";
    }

    public String toString() {
        return "ID: " + id + " | Priority: " + priority + " | Status: " + status +
                " | Creator: " + creator + " | Owner: " + owner +
                " | Description: " + description;
    }
}



