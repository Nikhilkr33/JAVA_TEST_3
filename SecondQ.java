package OPPS.String.Test3;

import java.util.HashMap;

class Book {
    String isbn;
    boolean available;

    Book(String isbn, boolean available) {
        this.isbn = isbn;
        this.available = available;
    }
}

class BookNotFoundException extends Exception {
    BookNotFoundException(String msg) {
        super(msg);
    }
}

class Library {
    HashMap<String, Book> books = new HashMap<>();
    int totalBooksCount = 0;

    void addBook(Book b) {
        books.put(b.isbn, b);
        if (b.available) totalBooksCount++;
    }

    void borrowBook(String isbn) throws BookNotFoundException {
        if (!books.containsKey(isbn))
            throw new BookNotFoundException("Book Not Found");

        Book b = books.get(isbn);

        if (!b.available)
            throw new IllegalStateException("Already Borrowed");

        b.available = false;
        totalBooksCount--;
        System.out.println("Borrowed");
    }
}

public class SecondQ {
    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook(new Book("ISBN123", true));
        lib.addBook(new Book("ISBN456", false));

        try {
            lib.borrowBook("ISBN123");
            System.out.println(lib.totalBooksCount);
            lib.borrowBook("ISBN456");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

