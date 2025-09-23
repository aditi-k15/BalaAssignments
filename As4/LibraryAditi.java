package As4;

class Library {
    private String name;
    public Library(String name) {
        this.name = name;
        System.out.println("Library: " + name);
    }

    class Book {
        private String title;
        public Book(String title) {
            this.title = title;
            System.out.println("Book added: " + title);
        }
        public void showDetails() {
            System.out.println(title + " at " + name);
        }
    }
    public Book addBook(String title) {
        return new Book(title);
    }
}

public class LibraryAditi{
    public static void main(String[] args) {
        Library lib = new Library("JustBooks Library");
        Library.Book b1 = lib.new Book("Harry Potter");
        b1.showDetails();
        Library.Book b2 = lib.addBook("Twilight");
        b2.showDetails();
    }
}
