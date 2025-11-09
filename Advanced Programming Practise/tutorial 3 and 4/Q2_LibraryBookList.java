import java.util.*;
class Book {
    String title;
    String author;

    Book(String t, String a) {
        title = t;
        author = a;
    }
}

public class Q2_LibraryBookList {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Book1", "A"),
            new Book("Book2", "B"),
            new Book("Book3", "A"),
            new Book("Book4", "C"),
            new Book("Book5", "A")
        };

        String searchAuthor = "A";
        System.out.println("Books by " + searchAuthor + ":");
        for (Book b : books) {
            if (b.author.equalsIgnoreCase(searchAuthor)) {
                System.out.println(b.title);
            }
        }
    }
}

