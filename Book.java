import java.util.ArrayList;
import java.util.List;

public class Book {
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    // empty constructor
    public Book() {
        this.title = null;
        this.author = null;
        this.id = 0;
        this.keywords = new ArrayList<>();
    }

    // Constructor with the variables
    public Book(String title, String author, int id, List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = new ArrayList<>(keywords);
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String newTitle) {
        this.title = newTitle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String newAuthor) {
        this.author = newAuthor;
    }

    public int getID() {
        return id;
    }

    public void setID(int newID) {
        this.id = newID;
    }

    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = new ArrayList<>(keywords);
    }
}