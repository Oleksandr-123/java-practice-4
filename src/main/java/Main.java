
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.println("1. Створити звичайну книгу");
            System.out.println("2. Створити електронну книгу");
            System.out.println("3. Створити друковану книгу");
            System.out.println("4. Показати всі книги");
            System.out.println("0. Вийти");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                break;
            }

            if (choice.equals("4")) {
                if (books.isEmpty()) {
                    System.out.println("Список книг порожній.");
                } else {
                    for (Book book : books) {
                        System.out.println(book);
                    }
                }
                continue;
            }

            if (!choice.equals("1") && !choice.equals("2") && !choice.equals("3")) {
                System.out.println("Некоректний пункт меню.");
                continue;
            }

            System.out.print("Назва: ");
            String title = scanner.nextLine();

            System.out.print("Автор: ");
            String author = scanner.nextLine();

            int year = readInt(scanner, "Рік видання: ");
            double price = readDouble(scanner, "Ціна: ");

            BookCategory category = readCategory(scanner);

            try {
                if (choice.equals("1")) {
                    books.add(new Book(title, author, year, price, category));
                } else if (choice.equals("2")) {
                    System.out.print("Формат файлу: ");
                    String format = scanner.nextLine();

                    double size = readDouble(scanner, "Розмір файлу (МБ): ");

                    books.add(new EBook(title, author, year, price,
                            category, format, size));
                } else {
                    int pages = readInt(scanner, "Кількість сторінок: ");

                    System.out.print("Тип обкладинки: ");
                    String cover = scanner.nextLine();

                    books.add(new PaperBook(title, author, year, price,
                            category, pages, cover));
                }

                System.out.println("Книгу успішно додано.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Програму завершено.");
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введіть число.");
            }
        }
    }

    private static BookCategory readCategory(Scanner scanner) {
        while (true) {
            System.out.println("Категорії: FICTION, EDUCATION, SCIENCE, HISTORY, OTHER");
            System.out.print("Категорія: ");

            try {
                return BookCategory.valueOf(scanner.nextLine().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Некоректна категорія.");
            }
        }
    }
}
