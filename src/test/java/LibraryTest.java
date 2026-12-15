import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Тести для перевірки винятків бібліотеки.
 */
public class LibraryTest {

    /**
     * Перевіряє виняток при додаванні книги з неправильною кількістю.
     */
    @Test
    public void testInvalidQuantity() {
        Library library = new Library();

        Book book = new StandardBook(
                "Тестова книга",
                "Тестовий автор",
                2020,
                100.0,
                BookCategory.FICTION
        );

        assertThrows(InvalidFieldValueException.class, () -> {
            library.addNewBook(book, 0);
        });
    }

    /**
     * Перевіряє виняток при видаленні відсутньої книги.
     */
    @Test
    public void testDeleteMissingBook() {
        Library library = new Library();

        Book book = new StandardBook(
                "Тестова книга",
                "Тестовий автор",
                2020,
                100.0,
                BookCategory.FICTION
        );

        assertThrows(ObjectNotFoundException.class, () -> {
            library.delete(book);
        });
    }

    /**
     * Перевіряє виняток при створенні книги з неправильною назвою.
     */
    @Test
    public void testInvalidBookTitle() {
        assertThrows(InvalidFieldValueException.class, () -> {
            new StandardBook(
                    "",
                    "Тестовий автор",
                    2020,
                    100.0,
                    BookCategory.FICTION
            );
        });
    }
}