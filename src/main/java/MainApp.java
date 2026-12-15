
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.UUID;

public class MainApp extends Application {

    private Library library = new Library();

    private TextField titleField = new TextField();
    private TextField authorField = new TextField();
    private TextField yearField = new TextField();
    private TextField priceField = new TextField();
    private TextField quantityField = new TextField("1");

    private ComboBox<BookCategory> categoryBox = new ComboBox<>();
    private ComboBox<String> typeBox = new ComboBox<>();

    private TextField extra1Field = new TextField();
    private TextField extra2Field = new TextField();

    private TextField uuidField = new TextField();

    private ListView<String> bookList = new ListView<>();
    private TextArea resultArea = new TextArea();

    @Override
    public void start(Stage stage) {

        categoryBox.getItems().addAll(BookCategory.values());
        categoryBox.setValue(BookCategory.OTHER);

        typeBox.getItems().addAll(
                "Звичайна книга",
                "Електронна книга",
                "Друкована книга",
                "Аудіокнига",
                "Навчальна книга"
        );
        typeBox.setValue("Звичайна книга");

        extra1Field.setPromptText("Додаткове поле 1");
        extra2Field.setPromptText("Додаткове поле 2");

        typeBox.setOnAction(event -> updateExtraFields());

        Button addButton = new Button("Додати книгу");
        addButton.setOnAction(event -> addBook());

        Button findButton = new Button("Знайти за UUID");
        findButton.setOnAction(event -> findBook());

        Button showButton = new Button("Показати всі книги");
        showButton.setOnAction(event -> showBooks());

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);

        form.add(new Label("Тип книги:"), 0, 0);
        form.add(typeBox, 1, 0);

        form.add(new Label("Назва:"), 0, 1);
        form.add(titleField, 1, 1);

        form.add(new Label("Автор:"), 0, 2);
        form.add(authorField, 1, 2);

        form.add(new Label("Рік:"), 0, 3);
        form.add(yearField, 1, 3);

        form.add(new Label("Ціна:"), 0, 4);
        form.add(priceField, 1, 4);

        form.add(new Label("Категорія:"), 0, 5);
        form.add(categoryBox, 1, 5);

        form.add(new Label("Кількість:"), 0, 6);
        form.add(quantityField, 1, 6);

        form.add(new Label("Додаткові дані:"), 0, 7);
        form.add(extra1Field, 1, 7);
        form.add(extra2Field, 1, 8);

        form.add(addButton, 1, 9);
        form.add(showButton, 1, 10);

        VBox searchBox = new VBox(8);
        searchBox.getChildren().addAll(
                new Label("Пошук книги за UUID:"),
                uuidField,
                findButton
        );

        resultArea.setEditable(false);
        resultArea.setPrefRowCount(7);

        VBox root = new VBox(12);
        root.setPadding(new Insets(15));

        root.getChildren().addAll(
                new Label("БІБЛІОТЕКА КНИГ"),
                form,
                new Label("Список книг:"),
                bookList,
                searchBox,
                new Label("Інформація:"),
                resultArea
        );

        updateExtraFields();

        Scene scene = new Scene(root, 650, 750);

        stage.setTitle("Бібліотека книг");
        stage.setScene(scene);
        stage.show();
    }

    private void updateExtraFields() {

        String type = typeBox.getValue();

        extra1Field.clear();
        extra2Field.clear();

        if (type.equals("Електронна книга")) {
            extra1Field.setPromptText("Формат файлу");
            extra2Field.setPromptText("Розмір файлу (МБ)");
        } else if (type.equals("Друкована книга")) {
            extra1Field.setPromptText("Кількість сторінок");
            extra2Field.setPromptText("Тип обкладинки");
        } else if (type.equals("Аудіокнига")) {
            extra1Field.setPromptText("Тривалість (хв)");
            extra2Field.setPromptText("Диктор");
        } else if (type.equals("Навчальна книга")) {
            extra1Field.setPromptText("Предмет");
            extra2Field.setPromptText("Клас");
        } else {
            extra1Field.setPromptText("Не використовується");
            extra2Field.setPromptText("Не використовується");
        }
    }

    private void addBook() {

        try {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            int year = Integer.parseInt(yearField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());

            BookCategory category = categoryBox.getValue();

            Book book;

            String type = typeBox.getValue();

            if (type.equals("Електронна книга")) {
                book = new EBook(
                        title, author, year, price, category,
                        extra1Field.getText().trim(),
                        Double.parseDouble(extra2Field.getText().trim())
                );
            } else if (type.equals("Друкована книга")) {
                book = new PaperBook(
                        title, author, year, price, category,
                        Integer.parseInt(extra1Field.getText().trim()),
                        extra2Field.getText().trim()
                );
            } else if (type.equals("Аудіокнига")) {
                book = new AudioBook(
                        title, author, year, price, category,
                        Integer.parseInt(extra1Field.getText().trim()),
                        extra2Field.getText().trim()
                );
            } else if (type.equals("Навчальна книга")) {
                book = new TextBook(
                        title, author, year, price, category,
                        extra1Field.getText().trim(),
                        Integer.parseInt(extra2Field.getText().trim())
                );
            } else {
                book = new StandardBook(title, author, year, price, category);
            }

            library.addNewBook(book, quantity);

            resultArea.setText("Книгу успішно додано.\nUUID: " + book.getUuid());

            showBooks();

        } catch (NumberFormatException e) {
            showError("Перевірте числові поля.");
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    private void showBooks() {

        bookList.getItems().clear();

        for (Library.BookEntry entry : library.getBooks()) {
            Book book = entry.getBook();

            String text = book.getTitle()
                    + " | UUID: " + book.getUuid();

            bookList.getItems().add(text);
        }
    }

    private void findBook() {

        try {
            UUID uuid = UUID.fromString(uuidField.getText().trim());

            Library.BookEntry entry = library.searchByUuid(uuid);

            if (entry == null) {
                resultArea.setText("Книгу не знайдено.");
            } else {
                resultArea.setText(
                        entry.getBook().toString()
                                + "\nКількість: " + entry.getQuantity()
                );
            }

        } catch (IllegalArgumentException e) {
            resultArea.setText("Некоректний формат UUID.");
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Помилка");
        alert.setHeaderText("Не вдалося виконати операцію");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
