
import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний базовий клас книги.
 */
public abstract class Book implements Comparable<Book>, Identifiable {

    private UUID uuid = UUID.randomUUID();

    private String title;
    private String author;
    private int year;
    private double price;
    private BookCategory category;

    /**
     * Створює нову книгу.
     */
    public Book(String title, String author, int year, double price, BookCategory category) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPrice(price);
        setCategory(category);
    }

    /**
     * Створює книгу з існуючим UUID.
     */
    public Book(String title, String author, int year, double price,
                BookCategory category, UUID uuid) {
        this(title, author, year, price, category);

        if (uuid == null) {
            throw new InvalidFieldValueException("UUID не може бути null.");
        }

        this.uuid = uuid;
    }

    /**
     * Створює копію книги.
     */
    public Book(Book book) {
        if (book == null) {
            throw new InvalidFieldValueException("Книга для копіювання не може бути null.");
        }

        this.uuid = book.uuid;
        this.title = book.title;
        this.author = book.author;
        this.year = book.year;
        this.price = book.price;
        this.category = book.category;
    }

    /** Повертає UUID книги. */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    /** Відновлює UUID книги під час завантаження. */
    void setUuid(UUID uuid) {
        if (uuid == null) {
            throw new InvalidFieldValueException("UUID не може бути null.");
        }

        this.uuid = uuid;
    }

    /** Повертає назву книги. */
    public String getTitle() {
        return title;
    }

    /** Встановлює назву книги. */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidFieldValueException("Назва книги не може бути порожньою.");
        }
        this.title = title;
    }

    /** Повертає автора книги. */
    public String getAuthor() {
        return author;
    }

    /** Встановлює автора книги. */
    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new InvalidFieldValueException("Автор не може бути порожнім.");
        }
        this.author = author;
    }

    /** Повертає рік видання. */
    public int getYear() {
        return year;
    }

    /** Встановлює рік видання. */
    public void setYear(int year) {
        if (year <= 0 || year > 2026) {
            throw new InvalidFieldValueException("Некоректний рік видання.");
        }
        this.year = year;
    }

    /** Повертає ціну книги. */
    public double getPrice() {
        return price;
    }

    /** Встановлює ціну книги. */
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new InvalidFieldValueException("Ціна повинна бути більшою за нуль.");
        }
        this.price = price;
    }

    /** Повертає категорію книги. */
    public BookCategory getCategory() {
        return category;
    }

    /** Встановлює категорію книги. */
    public void setCategory(BookCategory category) {
        if (category == null) {
            throw new InvalidFieldValueException("Категорія не може бути порожньою.");
        }
        this.category = category;
    }

    /**
     * Порівнює книги за назвою.
     */
    @Override
    public int compareTo(Book other) {
        int result = title.compareToIgnoreCase(other.title);

        if (result == 0) {
            result = title.compareTo(other.title);
        }

        return result;
    }

    /** Повертає текстове представлення книги. */
    @Override
    public String toString() {
        return "Book{uuid=" + uuid +
                ", title='" + title + "', author='" + author +
                "', year=" + year + ", price=" + price +
                ", category=" + category + "}";
    }

    /** Порівнює книгу з іншим об'єктом. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;

        return year == book.year &&
                Double.compare(book.price, price) == 0 &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author) &&
                category == book.category;
    }

    /** Повертає хеш-код книги. */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, year, price, category);
    }
}
