package library;

import library.books.Book;
import library.users.User;
import java.util.List;

public interface LibraryOperations<T extends Book> {
    void addUser(User user);
    void addBook(T book, String userId);
    void removeBook(String bookId, String userId);
    T searchBook(String bookId, String userId);
    List<T> getAllBooks();
}
