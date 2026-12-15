
import java.util.ArrayList;
import java.util.UUID;

/**
 * Клас бібліотеки для зберігання книг та їх кількості.
 */
public class Library {

    private ArrayList<BookEntry> books;

    /**
     * Створює бібліотеку.
     */
    public Library() {
        books = new ArrayList<>();
    }

    /**
     * Додає книгу або збільшує її кількість.
     */
    public void addNewBook(Book bk, int quantity) {
        if (bk == null || quantity <= 0) {
            throw new InvalidFieldValueException("Некоректні дані книги або кількості.");
        }

        for (BookEntry entry : books) {
            if (sameBook(entry.getBook(), bk)) {
                entry.setQuantity(entry.getQuantity() + quantity);
                return;
            }
        }

        books.add(new BookEntry(bk, quantity));
    }

    /**
     * Порівнює дві книги.
     */
    private boolean sameBook(Book first, Book second) {
        if (!first.equals(second)) {
            return false;
        }

        if (first.getClass() != second.getClass()) {
            return false;
        }

        if (first instanceof EBook) {
            EBook a = (EBook) first;
            EBook b = (EBook) second;

            return a.getFileFormat().equals(b.getFileFormat())
                    && a.getFileSizeMb() == b.getFileSizeMb();
        }

        if (first instanceof PaperBook) {
            PaperBook a = (PaperBook) first;
            PaperBook b = (PaperBook) second;

            return a.getPages() == b.getPages()
                    && a.getCoverType().equals(b.getCoverType());
        }

        if (first instanceof AudioBook) {
            AudioBook a = (AudioBook) first;
            AudioBook b = (AudioBook) second;

            return a.getDurationMinutes() == b.getDurationMinutes()
                    && a.getNarrator().equals(b.getNarrator());
        }

        if (first instanceof TextBook) {
            TextBook a = (TextBook) first;
            TextBook b = (TextBook) second;

            return a.getSubject().equals(b.getSubject())
                    && a.getGradeLevel() == b.getGradeLevel();
        }

        return true;
    }

    /**
     * Пошук книги за UUID.
     */
    public BookEntry searchByUuid(UUID uuid) {
        if (uuid == null) {
            return null;
        }

        for (BookEntry entry : books) {
            if (entry.getBook().getUuid().equals(uuid)) {
                return entry;
            }
        }

        return null;
    }

    /**
     * Модифікує книгу в бібліотеці.
     */
    public boolean update(Book existingObject, Book newObject) {
        if (newObject == null) {
            throw new InvalidFieldValueException("Нова книга не може бути null.");
        }

        if (existingObject == null || existingObject.getUuid() == null) {
            throw new ObjectNotFoundException("Книгу для оновлення не знайдено.");
        }

        UUID uuid = existingObject.getUuid();

        if (existingObject.getClass() != newObject.getClass()) {
            throw new InvalidFieldValueException("Тип нової книги не відповідає типу існуючої.");
        }

        for (BookEntry entry : books) {
            if (entry.getBook().getUuid().equals(uuid)) {
                newObject.setUuid(uuid);
                entry.book = newObject;
                return true;
            }
        }

        throw new ObjectNotFoundException("Книгу для оновлення не знайдено.");
    }

    /**
     * Видаляє книгу з бібліотеки.
     */
    public boolean delete(Book existingObject) {
        if (existingObject == null || existingObject.getUuid() == null) {
            throw new ObjectNotFoundException("Книгу для видалення не знайдено.");
        }

        UUID uuid = existingObject.getUuid();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBook().getUuid().equals(uuid)) {
                books.remove(i);
                return true;
            }
        }

        throw new ObjectNotFoundException("Книгу для видалення не знайдено.");
    }

    /**
     * Пошук книги за назвою.
     */
    public ArrayList<BookEntry> searchByTitle(String title) {
        ArrayList<BookEntry> result = new ArrayList<>();

        for (BookEntry entry : books) {
            if (entry.getBook().getTitle().equalsIgnoreCase(title)) {
                result.add(entry);
            }
        }

        return result;
    }

    /**
     * Пошук книги за автором.
     */
    public ArrayList<BookEntry> searchByAuthor(String author) {
        ArrayList<BookEntry> result = new ArrayList<>();

        for (BookEntry entry : books) {
            if (entry.getBook().getAuthor().equalsIgnoreCase(author)) {
                result.add(entry);
            }
        }

        return result;
    }

    /**
     * Пошук книги за категорією.
     */
    public ArrayList<BookEntry> searchByCategory(BookCategory category) {
        ArrayList<BookEntry> result = new ArrayList<>();

        for (BookEntry entry : books) {
            if (entry.getBook().getCategory() == category) {
                result.add(entry);
            }
        }

        return result;
    }

    /**
     * Пошук книги за роком видання.
     */
    public ArrayList<BookEntry> searchByYear(int year) {
        ArrayList<BookEntry> result = new ArrayList<>();

        for (BookEntry entry : books) {
            if (entry.getBook().getYear() == year) {
                result.add(entry);
            }
        }

        return result;
    }

    /**
     * Повертає список книг бібліотеки.
     */
    public ArrayList<BookEntry> getBooks() {
        return books;
    }

    /**
     * Клас для зберігання книги та її кількості.
     */
    public static class BookEntry {

        private Book book;
        private int quantity;

        public BookEntry(Book book, int quantity) {
            if (book == null || quantity <= 0) {
                throw new InvalidFieldValueException("Некоректні дані книги або кількості.");
            }

            this.book = book;
            this.quantity = quantity;
        }

        public Book getBook() {
            return book;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            if (quantity <= 0) {
                throw new InvalidFieldValueException("Кількість книг повинна бути більшою за нуль.");
            }

            this.quantity = quantity;
        }
    }
}
