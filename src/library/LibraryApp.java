package library;

import library.books.*;
import library.users.*;

public class LibraryApp {
    public static void main(String[] args) {
        LibrarySystem<Book> library = new LibrarySystem<>();


        for (int i = 1; i <= 5; i++)
            library.addUser(new Librarian("L" + i, "Библиотекарь " + i));


        for (int i = 1; i <= 5; i++)
            library.addUser(new Reader("R" + i, "Читатель " + i));


        for (int i = 1; i <= 5; i++)
            library.addBook(new PrintedBook("P" + i, "Печатная " + i, "Автор " + i, 2000 + i, true, 100 + i), "L1");


        for (int i = 1; i <= 5; i++)
            library.addBook(new EBook("E" + i, "Электронная " + i, "Автор " + i, 2010 + i, true, 2.5 + i), "L2");


        for (int i = 1; i <= 10; i++) {
            Book found = library.searchBook((i <= 5 ? "P" : "E") + (i <= 5 ? i : i - 5), "R1");
            if (found != null) System.out.println(found);
        }


        System.out.println("\n--- Симуляция ошибок ---");
        library.removeBook("X1", "L1"); // Книга не найдена
        library.addBook(new PrintedBook("Z1", "Ошибка", "Автор", 2020, true, 300), "R1"); // Ошибка доступа
        library.searchBook("P1", "NO_USER"); // Пользователь не найден
    }
}
