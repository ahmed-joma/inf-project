package searchengine;

public class Document {
    private int id;
    private String title;
    private String content;
    private int length;

    public Document(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.length = 0;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    
    public int getLength() { return length; }
    public void setLength(int length) { this.length = length; }
}
