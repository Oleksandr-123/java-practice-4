
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    private static final String FILE_NAME = "input.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        loadBooks(library);

        while (true) {
            System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Показати всі об'єкти");
            System.out.println("4. Вивести відсортовану інформацію про всі книги");
            System.out.println("5. Вийти");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                searchMenu(scanner, library);
            } else if (choice.equals("2")) {
                createBook(scanner, library);
            } else if (choice.equals("3")) {
                showAllBooks(library);
            } else if (choice.equals("4")) {
                showSortedBooks(scanner, library);
            } else if (choice.equals("5")) {
                saveBooks(library);
                break;
            } else {
                System.out.println("Некоректний пункт меню.");
            }
        }

        scanner.close();
        System.out.println("Програму завершено.");
    }

  
private static void searchMenu(Scanner scanner, Library library) {

    while (true) {
        System.out.println("\n--- ПОШУК ОБ'ЄКТА ---");
        System.out.println("1. Пошук за назвою");
        System.out.println("2. Пошук за автором");
        System.out.println("3. Пошук за категорією");
        System.out.println("4. Пошук за роком видання");
        System.out.println("5. Пошук за UUID");
        System.out.println("0. Повернутися до головного меню");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Введіть назву книги: ");
            String title = scanner.nextLine();
            showSearchResults(library.searchByTitle(title));

        } else if (choice.equals("2")) {
            System.out.print("Введіть автора: ");
            String author = scanner.nextLine();
            showSearchResults(library.searchByAuthor(author));

        } else if (choice.equals("3")) {
            BookCategory category = readCategory(scanner);
            showSearchResults(library.searchByCategory(category));

        } else if (choice.equals("4")) {
            int year = readInt(scanner, "Введіть рік видання: ");
            showSearchResults(library.searchByYear(year));

        } else if (choice.equals("5")) {
            System.out.print("Введіть UUID книги: ");
            String uuidText = scanner.nextLine();

            try {
                UUID uuid = UUID.fromString(uuidText.trim());
                Library.BookEntry entry = library.searchByUuid(uuid);

                if (entry == null) {
                    System.out.println("Книгу не знайдено.");
                } else {
                    System.out.println("\nЗнайдену книгу:");
                    System.out.println(entry.getBook());
                    System.out.println("Кількість: " + entry.getQuantity());
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Некоректний формат UUID.");
            }

        } else if (choice.equals("0")) {
            return;
        } else {
            System.out.println("Некоректний пункт меню.");
        }
    }
}
private static void showSearchResults(
            ArrayList<Library.BookEntry> results) {

        if (results.isEmpty()) {
            System.out.println("Об'єктів за заданими критеріями не знайдено.");
            return;
        }

        System.out.println("\nЗнайдені об'єкти:");

        for (Library.BookEntry entry : results) {
            System.out.println(entry.getBook());
            System.out.println("Кількість: " + entry.getQuantity());
        }
    }

    private static void showAllBooks(Library library) {

        ArrayList<Library.BookEntry> books = library.getBooks();

        if (books.isEmpty()) {
            System.out.println("Список книг порожній.");
            return;
        }

        for (Library.BookEntry entry : books) {
            System.out.println(entry.getBook());
            System.out.println("Кількість: " + entry.getQuantity());
        }
    }

    private static void showSortedBooks(
            Scanner scanner, Library library) {

        while (true) {
            System.out.println("\nОберіть критерій сортування:");
            System.out.println("1. Сортувати за назвою книги");
            System.out.println("2. Сортувати за автором");
            System.out.println("3. Сортувати за роком видання (від нових до старих)");
            System.out.println("0. Повернутися в головне меню");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                return;
            }

            ArrayList<Library.BookEntry> books =
                    new ArrayList<Library.BookEntry>(library.getBooks());

            if (books.isEmpty()) {
                System.out.println("Список книг порожній.");
                return;
            }

            if (choice.equals("1")) {

                Comparator<Library.BookEntry> comparator =
                        (first, second) ->
                                first.getBook().getTitle().compareToIgnoreCase(
                                        second.getBook().getTitle());

                Collections.sort(books, comparator);

            } else if (choice.equals("2")) {

                Comparator<Library.BookEntry> comparator =
                        (first, second) ->
                                first.getBook().getAuthor().compareToIgnoreCase(
                                        second.getBook().getAuthor());

                Collections.sort(books, comparator);

            } else if (choice.equals("3")) {

                Comparator<Library.BookEntry> comparator =
                        (first, second) -> Integer.compare(
                                second.getBook().getYear(),
                                first.getBook().getYear());

                Collections.sort(books, comparator);

            } else {
                System.out.println("Некоректний пункт меню.");
                continue;
            }

            System.out.println("\n--- ВІДСОРТОВАНИЙ СПИСОК КНИГ ---");

            for (Library.BookEntry entry : books) {
                System.out.println(entry.getBook());
                System.out.println("Кількість: " + entry.getQuantity());
            }
        }
    }

    private static void loadBooks(Library library) {

        Path path = Paths.get(FILE_NAME);

        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
                System.out.println("Файл створено. Список книг порожній.");
                return;
            }

            try (BufferedReader reader = Files.newBufferedReader(
                    path, StandardCharsets.UTF_8)) {

                String line;
                int lineNumber = 0;

                while ((line = reader.readLine()) != null) {
                    lineNumber++;

                    if (line.trim().isEmpty()) {
                        continue;
                    }

                    try {
                        String[] parts = line.split("\\|", -1);
                        int quantity = 1;

                        if (parts.length == 8 || parts.length == 10) {
                            quantity = Integer.parseInt(
                                    parts[parts.length - 2]);
                        } else if (parts.length == 7 || parts.length == 9) {
                            quantity = Integer.parseInt(
                                    parts[parts.length - 1]);
                        }

                        Book book = parseBook(line);
                        library.addNewBook(book, quantity);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Помилка у рядку " + lineNumber
                                + ". Запис пропущено.");
                    }
                }
            }

            System.out.println("Завантажено записів: "
                    + library.getBooks().size());

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    private static Book parseBook(String line) {

        String[] parts = line.split("\\|", -1);

        boolean hasUuid = parts.length == 8 || parts.length == 10;
        boolean hasQuantity = hasUuid
                || parts.length == 7 || parts.length == 9;

        int dataLength = parts.length;

        if (hasUuid) {
            dataLength -= 2;
        } else if (hasQuantity) {
            dataLength--;
        }

        if (dataLength != 6 && dataLength != 8) {
            throw new IllegalArgumentException("Некоректний формат запису.");
        }

        String type = parts[0];
        String title = decode(parts[1]);
        String author = decode(parts[2]);
        int year = Integer.parseInt(parts[3]);
        double price = Double.parseDouble(parts[4]);
        BookCategory category = BookCategory.valueOf(parts[5]);

        UUID uuid = null;

        if (hasUuid) {
            uuid = UUID.fromString(parts[parts.length - 1]);
        }

        Book book;

        if (type.equals("BOOK") && dataLength == 6) {
            book = new StandardBook(title, author, year, price, category);

        } else if (dataLength == 8 && type.equals("EBOOK")) {
            book = new EBook(title, author, year, price, category,
                    decode(parts[6]), Double.parseDouble(parts[7]));

        } else if (dataLength == 8 && type.equals("PAPERBOOK")) {
            book = new PaperBook(title, author, year, price, category,
                    Integer.parseInt(parts[6]), decode(parts[7]));

        } else if (dataLength == 8 && type.equals("AUDIOBOOK")) {
            book = new AudioBook(title, author, year, price, category,
                    Integer.parseInt(parts[6]), decode(parts[7]));

        } else if (dataLength == 8 && type.equals("TEXTBOOK")) {
            book = new TextBook(title, author, year, price, category,
                    decode(parts[6]), Integer.parseInt(parts[7]));

        } else {
            throw new IllegalArgumentException("Невідомий тип книги.");
        }

        if (uuid != null) {
            book.setUuid(uuid);
        }

        return book;
    }

    private static void saveBooks(Library library) {

        Path path = Paths.get(FILE_NAME);

        try (BufferedWriter writer = Files.newBufferedWriter(
                path, StandardCharsets.UTF_8)) {

            for (Library.BookEntry entry : library.getBooks()) {
                writer.write(serializeBook(
                        entry.getBook(), entry.getQuantity()));
                writer.newLine();
            }

            System.out.println("Книги збережено у файл.");

        } catch (IOException e) {
            System.out.println("Помилка збереження файлу: " + e.getMessage());
        }
    }

    private static String serializeBook(Book book, int quantity) {

        String common = encode(book.getTitle()) + "|"
                + encode(book.getAuthor()) + "|"
                + book.getYear() + "|"
                + book.getPrice() + "|"
                + book.getCategory();

        String result;

        if (book instanceof EBook) {
            EBook ebook = (EBook) book;

            result = "EBOOK|" + common + "|"
                    + encode(ebook.getFileFormat()) + "|"
                    + ebook.getFileSizeMb();

        } else if (book instanceof PaperBook) {
            PaperBook paperBook = (PaperBook) book;

            result = "PAPERBOOK|" + common + "|"
                    + paperBook.getPages() + "|"
                    + encode(paperBook.getCoverType());

        } else if (book instanceof AudioBook) {
            AudioBook audioBook = (AudioBook) book;

            result = "AUDIOBOOK|" + common + "|"
                    + audioBook.getDurationMinutes() + "|"
                    + encode(audioBook.getNarrator());

        } else if (book instanceof TextBook) {
            TextBook textBook = (TextBook) book;

            result = "TEXTBOOK|" + common + "|"
                    + encode(textBook.getSubject()) + "|"
                    + textBook.getGradeLevel();

        } else {
            result = "BOOK|" + common;
        }

        return result + "|" + quantity + "|" + book.getUuid();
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

    private static void createBook(Scanner scanner, Library library) {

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
            Book book;

            if (choice.equals("1")) {
                book = new StandardBook(title, author, year, price, category);

            } else if (choice.equals("2")) {
                System.out.print("Формат файлу: ");
                String format = scanner.nextLine();

                double size = readDouble(scanner, "Розмір файлу (МБ): ");

                book = new EBook(title, author, year, price,
                        category, format, size);

            } else if (choice.equals("3")) {
                int pages = readInt(scanner, "Кількість сторінок: ");

                System.out.print("Тип обкладинки: ");
                String cover = scanner.nextLine();

                book = new PaperBook(title, author, year, price,
                        category, pages, cover);

            } else if (choice.equals("4")) {
                int duration = readInt(scanner, "Тривалість (хвилини): ");

                System.out.print("Диктор: ");
                String narrator = scanner.nextLine();

                book = new AudioBook(title, author, year, price,
                        category, duration, narrator);

            } else {
                System.out.print("Предмет: ");
                String subject = scanner.nextLine();

                int grade = readInt(scanner, "Клас навчання: ");

                book = new TextBook(title, author, year, price,
                        category, subject, grade);
            }

            int quantity = readInt(scanner, "Кількість книг: ");

            library.addNewBook(book, quantity);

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
