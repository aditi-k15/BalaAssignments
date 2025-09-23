package As6;

import java.util.TreeSet;

class LibraryCatalog{
    private TreeSet<String> books = new TreeSet<>();
    public void addBook(String title) {
        if (books.add(title)) {
            System.out.println("Book added: " + title);
        } else {
            System.out.println("Duplicate book not allowed: " + title);
        }
    }
    public void displaySortedBooks() {
        System.out.println("Books in catalog (sorted): " + books);
    }
    public static void main(String[] args) {
        LibraryCatalog catalog = new LibraryCatalog();
        catalog.addBook("Java Programming");
        catalog.addBook("Data Structures");
        catalog.addBook("Algorithms");
        catalog.addBook("Python Basics");
        catalog.addBook("Web Development");
        catalog.displaySortedBooks();
    }
}

