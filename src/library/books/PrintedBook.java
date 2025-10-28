package library.books;

public class PrintedBook extends Book {
    public int pages;

    public PrintedBook(String id, String title, String author, int year, boolean available, int pages) {
        super(id, title, author, year, available);
        this.pages = pages;
    }

    @Override
    public String getType() {
        return "Печатная книга";
    }
}
