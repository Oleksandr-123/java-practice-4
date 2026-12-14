/**
 * Клас звичайної книги.
 */
public class StandardBook extends Book {

    public StandardBook(String title, String author, int year,
                        double price, BookCategory category) {
        super(title, author, year, price, category);
    }

    public StandardBook(Book book) {
        super(book);
    }
}