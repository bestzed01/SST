package backend;

public class MissionLog {

    private int id;
    private String title;
    private String date;
    private String details;

    // Constructor
    public MissionLog(int id, String title, String date, String details) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.details = details;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getDetails() { return details; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDate(String date) { this.date = date; }
    public void setDetails(String details) { this.details = details; }
}
