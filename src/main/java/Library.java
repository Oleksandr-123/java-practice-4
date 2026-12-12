/**
 * Клас бібліотеки, який зберігає список книг.
 */
public class Library {

    private Book[] books;

    /**
     * Створює бібліотеку зі списком книг.
     */
    public Library(Book[] books) {
        if (books == null) {
            throw new IllegalArgumentException("Список книг не може бути null.");
        }

        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                throw new IllegalArgumentException("Список не може містити null.");
            }
        }

        this.books = books;
    }

    /** Виводить список книг. */
    public void displayBooks() {
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    /** Повертає кількість книг у бібліотеці. */
    public int getBookCount() {
        return books.length;
    }
}