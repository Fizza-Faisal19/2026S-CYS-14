import java.util.ArrayList;

class Book {

    String title;
    boolean issued;

    Book(String title) {
        this.title = title;
        issued = false;
    }
}

class Member {

    String name;
    ArrayList<Book> borrowedBooks = new ArrayList<>();

    Member(String name) {
        this.name = name;
    }
}

class Library {

    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void borrowBook(Member m, Book b) {

        if (!books.contains(b)) {
            System.out.println("Book not found");
        }

        else if (b.issued) {
            System.out.println("Book already issued");
        }

        else if (m.borrowedBooks.size() >= 3) {
            System.out.println("Maximum limit reached");
        }

        else {
            b.issued = true;
            m.borrowedBooks.add(b);

            System.out.println(m.name + " borrowed " + b.title);
        }

        showStatus(m, b);
    }

    void returnBook(Member m, Book b) {

        if (m.borrowedBooks.remove(b)) {

            b.issued = false;

            System.out.println(m.name + " returned " + b.title);
        }

        else {
            System.out.println("This book was not borrowed by this member");
        }

        showStatus(m, b);
    }

    void showStatus(Member m, Book b) {

        System.out.println("Book: " + b.title);

        if (b.issued)
            System.out.println("Status: Issued");
        else
            System.out.println("Status: Available");

        System.out.println("Borrowed Books: "
                + m.borrowedBooks.size());

        System.out.println("--------------------");
    }
}

public class Task49 {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("Java");
        Book b2 = new Book("Python");
        Book b3 = new Book("C++");
        Book b4 = new Book("Database");

        Member m1 = new Member("Ali");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);

        library.borrowBook(m1, b1);
        library.borrowBook(m1, b2);
        library.borrowBook(m1, b3);

        library.borrowBook(m1, b4);

        library.returnBook(m1, b2);

        library.borrowBook(m1, b4);
    }
}