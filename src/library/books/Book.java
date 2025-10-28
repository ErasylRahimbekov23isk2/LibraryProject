package library.books;

public abstract class Book {
    public String id;
    public String title;
    public String author;
    public int year;
    public boolean available;

    public Book(String id, String title, String author, int year, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = available;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + ": " + title + " (" + author + ", " + year + ")";
    }
}
