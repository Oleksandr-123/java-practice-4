
import java.util.Objects;

/**
 * Клас книги.
 * Зберігає інформацію про книгу.
 */
public class Book {

    private String title;
    private String author;
    private int year;
    private double price;

    private static int objectCount = 0;

    /**
     * Створює нову книгу.
     */
    public Book(String title, String author, int year, double price) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPrice(price);
        objectCount++;
    }

    /**
     * Конструктор копіювання.
     */
    public Book(Book book) {
        this(book.title, book.author, book.year, book.price);
    }

    /**
     * Повертає кількість створених книг.
     */
    public static int getObjectCount() {
        return objectCount;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва книги не може бути порожньою.");
        }
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Автор не може бути порожнім.");
        }
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year <= 0 || year > 2026) {
            throw new IllegalArgumentException("Некоректний рік видання.");
        }
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Ціна повинна бути більшою за нуль.");
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author +
                "', year=" + year + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;

        return year == book.year &&
                Double.compare(book.price, price) == 0 &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year, price);
    }
}
