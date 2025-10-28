package library;

import library.books.Book;
import library.errors.*;
import library.users.*;
import java.util.*;

public class LibrarySystem<T extends Book> implements LibraryOperations<T> {
    private Map<String, T> books = new HashMap<>();
    private Map<String, User> users = new HashMap<>();

    @Override
    public void addUser(User user) {
        users.put(user.id, user);
    }

    private void checkUser(String id) throws UserNotFoundException {
        if (!users.containsKey(id)) throw new UserNotFoundException("Пользователь не найден: " + id);
    }

    private boolean isLibrarian(String id) {
        return users.get(id) instanceof Librarian;
    }

    @Override
    public void addBook(T book, String userId) {
        try {
            checkUser(userId);
            if (!isLibrarian(userId))
                throw new AccessDeniedException("Нет прав на добавление книги");
            books.put(book.id, book);
            System.out.println("Добавлена книга: " + book.title);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    @Override
    public void removeBook(String bookId, String userId) {
        try {
            checkUser(userId);
            if (!isLibrarian(userId))
                throw new AccessDeniedException("Нет прав на удаление книги");
            if (!books.containsKey(bookId))
                throw new BookNotFoundException("Книга не найдена: " + bookId);
            books.remove(bookId);
            System.out.println("Книга удалена: " + bookId);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    @Override
    public T searchBook(String bookId, String userId) {
        try {
            checkUser(userId);
            if (!books.containsKey(bookId))
                throw new BookNotFoundException("Книга не найдена: " + bookId);
            return books.get(bookId);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<T> getAllBooks() {
        return new ArrayList<>(books.values());
    }
}
