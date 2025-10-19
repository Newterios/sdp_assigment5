package domain;

public class Course {
    private String id;
    private String title;
    private String description;
    private double price;

    public Course(String id, String title, String description, double price) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Course: " + title + " | " + description + " | Price: $" + price;
    }
}