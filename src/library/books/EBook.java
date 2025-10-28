package library.books;

public class EBook extends Book {
    public double fileSizeMB;

    public EBook(String id, String title, String author, int year, boolean available, double fileSizeMB) {
        super(id, title, author, year, available);
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getType() {
        return "Электронная книга";
    }
}
