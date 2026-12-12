
public class Library {

    private Book[] books;

    public Library(Book[] books) {
        if (books == null) {
            throw new IllegalArgumentException("Список книг не може бути null.");
        }
        this.books = books;
    }

    public void displayBooks() {
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    public int getBookCount() {
        return books.length;
    }
}
