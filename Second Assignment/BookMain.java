
public class BookMain {
    static class Book {
        private String title;
        private String author;
        private double price;
        private static int totalBooks = 0;
        public static final String CATEGORY = "Literature";

        public Book() {
            this("Unknown", "Unknown", 0.0);
        }

        public Book(String title, String author, double price) {
            setTitle(title);
            setAuthor(author);
            setPrice(price);
            totalBooks++;
        }

        public String getTitle() {
            return title;
        }
        public void setTitle(String title) {
            this.title = (title != null && !title.isEmpty()) ? title : "Unknown";
        }
        public String getAuthor() {
            return author;
        }
        public void setAuthor(String author) {
            this.author = (author != null && !author.isEmpty()) ? author : "Unknown";
        }
        public double getPrice() {
            return price;
        }
        public void setPrice(double price) {
            this.price = (price >= 0) ? price : 0.0;
        }

        public String getBookDetails() {
            return "Title: " + title + ", Author: " + author + ", Price: Rs" + price;
        }
        public final void printCategory() {
            System.out.println("Category: " + CATEGORY);
        }

        public static int getTotalBooks() {
            return totalBooks;
        }
    }

    static class EBook extends Book {
        private double fileSize;
        public EBook() {
            super();
            this.fileSize = 0.0;
        }
        public EBook(String title, String author, double price, double fileSize) {
            super(title, author, price);
            this.fileSize = (fileSize >= 0) ? fileSize : 0.0;
        }

        @Override
        public String getBookDetails() {
            return super.getBookDetails() + ", File Size: " + fileSize ;
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book("ABC", "abc", 25.5);
        EBook ebook1 = new EBook("IEWU", "Colleen", 15.0, 2.5);
        System.out.println(book1.getBookDetails());
        System.out.println(ebook1.getBookDetails());
        book1.printCategory();
        System.out.println("Total books: " + Book.getTotalBooks());
    }
}
