public class Notification {

    private String id;
    private String type;
    private String message;
    private String timestamp;

    public Notification(String i, String t, String m, String time) {
        id = i;
        type = t;
        message = m;
        timestamp = time;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }
}