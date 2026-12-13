
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.println("1. Створити новий об'єкт");
            System.out.println("2. Показати всі об'єкти");
            System.out.println("3. Вийти");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                createBook(scanner, books);
            } else if (choice.equals("2")) {
                if (books.isEmpty()) {
                    System.out.println("Список книг порожній.");
                } else {
                    for (Book book : books) {
                        System.out.println(book);
                    }
                }
            } else if (choice.equals("3")) {
                break;
            } else {
                System.out.println("Некоректний пункт меню.");
            }
        }

        scanner.close();
        System.out.println("Програму завершено.");
    }

    private static void createBook(Scanner scanner, ArrayList<Book> books) {

        System.out.println("\n--- СТВОРЕННЯ ОБ'ЄКТА ---");
        System.out.println("1. Звичайна книга");
        System.out.println("2. Електронна книга");
        System.out.println("3. Друкована книга");
        System.out.println("4. Аудіокнига");
        System.out.println("5. Навчальна книга");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine();

        if (choice.equals("0")) {
            return;
        }

        if (!choice.matches("[1-5]")) {
            System.out.println("Некоректний пункт меню.");
            return;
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

            } else if (choice.equals("3")) {
                int pages = readInt(scanner, "Кількість сторінок: ");

                System.out.print("Тип обкладинки: ");
                String cover = scanner.nextLine();

                books.add(new PaperBook(title, author, year, price,
                        category, pages, cover));

            } else if (choice.equals("4")) {
                int duration = readInt(scanner, "Тривалість (хвилини): ");

                System.out.print("Диктор: ");
                String narrator = scanner.nextLine();

                books.add(new AudioBook(title, author, year, price,
                        category, duration, narrator));

            } else if (choice.equals("5")) {
                System.out.print("Предмет: ");
                String subject = scanner.nextLine();

                int grade = readInt(scanner, "Клас навчання: ");

                books.add(new TextBook(title, author, year, price,
                        category, subject, grade));
            }

            System.out.println("Книгу успішно додано.");

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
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
