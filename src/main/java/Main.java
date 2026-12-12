
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Book[] books = new Book[5];

        books[0] = new Book("Kobzar", "Taras Shevchenko", 1840, 350.0, BookCategory.HISTORY);
        books[1] = new Book("1984", "George Orwell", 1949, 280.5, BookCategory.FICTION);
        books[2] = new Book("Clean Code", "Robert Martin", 2008, 600.0, BookCategory.EDUCATION);
        books[3] = new Book("Effective Java", "Joshua Bloch", 2018, 750.0, BookCategory.EDUCATION);

        System.out.println("Введіть дані п'ятої книги:");

        String title;
        do {
            System.out.print("Назва: ");
            title = scanner.nextLine();
        } while (title.trim().isEmpty());

        String author;
        do {
            System.out.print("Автор: ");
            author = scanner.nextLine();
        } while (author.trim().isEmpty());

        int year = 0;
        while (year <= 0 || year > 2026) {
            System.out.print("Рік видання: ");
            try {
                year = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                year = 0;
            }
        }

        double price = 0;
        while (price <= 0 || !Double.isFinite(price)) {
            System.out.print("Ціна: ");
            try {
                price = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                price = 0;
            }
        }

        BookCategory category = BookCategory.OTHER;

        while (true) {
            System.out.println("Категорії: FICTION, EDUCATION, SCIENCE, HISTORY, OTHER");
            System.out.print("Категорія: ");

            try {
                category = BookCategory.valueOf(scanner.nextLine().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Некоректна категорія.");
            }
        }

        books[4] = new Book(title, author, year, price, category);

        System.out.println("\n--- Бібліотека ---");

        Library library = new Library(books);
        library.displayBooks();

        System.out.println("Кількість книг у бібліотеці: " + library.getBookCount());

        System.out.println("\n--- Конструктор копіювання ---");

        Book copiedBook = new Book(books[0]);
        System.out.println("Копія книги: " + copiedBook);

        System.out.println("\nКількість створених книг: " + Book.getObjectCount());

        System.out.println("Результат equals: " + books[0].equals(books[4]));

        scanner.close();
    }
}
