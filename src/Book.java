public class Book {

    private String title;
    private String author;
    private boolean isAvailable;

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    Book(String title, String author) {
        this.title       = title;
        this.author      = author;
        this.isAvailable = true;
    }
}





























