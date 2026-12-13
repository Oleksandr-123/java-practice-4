
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "input.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        loadBooks(books);

        while (true) {
            System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Показати всі об'єкти");
            System.out.println("4. Вийти");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                searchMenu(scanner, books);
            } else if (choice.equals("2")) {
                createBook(scanner, books);
            } else if (choice.equals("3")) {
                showAllBooks(books);
            } else if (choice.equals("4")) {
                saveBooks(books);
                break;
            } else {
                System.out.println("Некоректний пункт меню.");
            }
        }

        scanner.close();
        System.out.println("Програму завершено.");
    }

    private static void searchMenu(Scanner scanner, ArrayList<Book> books) {

        while (true) {
            System.out.println("\n--- ПОШУК ОБ'ЄКТА ---");
            System.out.println("1. Пошук за назвою");
            System.out.println("2. Пошук за автором");
            System.out.println("3. Пошук за категорією");
            System.out.println("4. Пошук за роком видання");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Введіть назву книги: ");
                String title = scanner.nextLine();
                showSearchResults(searchByTitle(books, title));

            } else if (choice.equals("2")) {
                System.out.print("Введіть автора: ");
                String author = scanner.nextLine();
                showSearchResults(searchByAuthor(books, author));

            } else if (choice.equals("3")) {
                BookCategory category = readCategory(scanner);
                showSearchResults(searchByCategory(books, category));

            } else if (choice.equals("4")) {
                int year = readInt(scanner, "Введіть рік видання: ");
                showSearchResults(searchByYear(books, year));

            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Некоректний пункт меню.");
            }
        }
    }

    private static ArrayList<Book> searchByTitle(
            ArrayList<Book> books, String title) {

        ArrayList<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                results.add(book);
            }
        }

        return results;
    }

    private static ArrayList<Book> searchByAuthor(
            ArrayList<Book> books, String author) {

        ArrayList<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }

        return results;
    }

    private static ArrayList<Book> searchByCategory(
            ArrayList<Book> books, BookCategory category) {

        ArrayList<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getCategory() == category) {
                results.add(book);
            }
        }

        return results;
    }

    private static ArrayList<Book> searchByYear(
            ArrayList<Book> books, int year) {

        ArrayList<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getYear() == year) {
                results.add(book);
            }
        }

        return results;
    }

    private static void showSearchResults(ArrayList<Book> results) {

        if (results.isEmpty()) {
            System.out.println("Об'єктів за заданими критеріями не знайдено.");
            return;
        }

        System.out.println("\nЗнайдені об'єкти:");

        for (Book book : results) {
            System.out.println(book);
        }
    }

    private static void showAllBooks(ArrayList<Book> books) {

        if (books.isEmpty()) {
            System.out.println("Список книг порожній.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void loadBooks(ArrayList<Book> books) {

        Path path = Paths.get(FILE_NAME);

        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
                System.out.println("Файл створено. Список книг порожній.");
                return;
            }

            BufferedReader reader = Files.newBufferedReader(
                    path, StandardCharsets.UTF_8);

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    books.add(parseBook(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Помилка у рядку " + lineNumber
                            + ". Запис пропущено.");
                }
            }

            reader.close();

            System.out.println("Завантажено книг: " + books.size());

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    private static Book parseBook(String line) {

        String[] parts = line.split("\\|", -1);

        if (parts.length != 6 && parts.length != 8) {
            throw new IllegalArgumentException("Некоректний формат запису.");
        }

        String type = parts[0];
        String title = decode(parts[1]);
        String author = decode(parts[2]);
        int year = Integer.parseInt(parts[3]);
        double price = Double.parseDouble(parts[4]);
        BookCategory category = BookCategory.valueOf(parts[5]);

        if (type.equals("BOOK") && parts.length == 6) {
            return new Book(title, author, year, price, category);
        }

        if (parts.length != 8) {
            throw new IllegalArgumentException("Некоректна кількість полів.");
        }

        if (type.equals("EBOOK")) {
            return new EBook(title, author, year, price, category,
                    decode(parts[6]), Double.parseDouble(parts[7]));
        }

        if (type.equals("PAPERBOOK")) {
            return new PaperBook(title, author, year, price, category,
                    Integer.parseInt(parts[6]), decode(parts[7]));
        }

        if (type.equals("AUDIOBOOK")) {
            return new AudioBook(title, author, year, price, category,
                    Integer.parseInt(parts[6]), decode(parts[7]));
        }

        if (type.equals("TEXTBOOK")) {
            return new TextBook(title, author, year, price, category,
                    decode(parts[6]), Integer.parseInt(parts[7]));
        }

        throw new IllegalArgumentException("Невідомий тип книги.");
    }

    private static void saveBooks(ArrayList<Book> books) {

        Path path = Paths.get(FILE_NAME);

        try {
            BufferedWriter writer = Files.newBufferedWriter(
                    path, StandardCharsets.UTF_8);

            for (Book book : books) {
                writer.write(serializeBook(book));
                writer.newLine();
            }

            writer.close();

            System.out.println("Книги збережено у файл.");

        } catch (IOException e) {
            System.out.println("Помилка збереження файлу: " + e.getMessage());
        }
    }

    private static String serializeBook(Book book) {

        String common = encode(book.getTitle()) + "|"
                + encode(book.getAuthor()) + "|"
                + book.getYear() + "|"
                + book.getPrice() + "|"
                + book.getCategory();

        if (book instanceof EBook) {
            EBook ebook = (EBook) book;

            return "EBOOK|" + common + "|"
                    + encode(ebook.getFileFormat()) + "|"
                    + ebook.getFileSizeMb();
        }

        if (book instanceof PaperBook) {
            PaperBook paperBook = (PaperBook) book;

            return "PAPERBOOK|" + common + "|"
                    + paperBook.getPages() + "|"
                    + encode(paperBook.getCoverType());
        }

        if (book instanceof AudioBook) {
            AudioBook audioBook = (AudioBook) book;

            return "AUDIOBOOK|" + common + "|"
                    + audioBook.getDurationMinutes() + "|"
                    + encode(audioBook.getNarrator());
        }

        if (book instanceof TextBook) {
            TextBook textBook = (TextBook) book;

            return "TEXTBOOK|" + common + "|"
                    + encode(textBook.getSubject()) + "|"
                    + textBook.getGradeLevel();
        }

        return "BOOK|" + common;
    }

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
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
