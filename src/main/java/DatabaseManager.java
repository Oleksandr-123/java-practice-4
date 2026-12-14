
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;

/**
 * Клас для роботи з базою даних.
 */
public class DatabaseManager {

    private String url;
    private String user;
    private String password;

    /**
     * Завантажує налаштування підключення.
     */
    public DatabaseManager(String configPath) throws IOException {

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(
                Paths.get(configPath))) {
            properties.load(input);
        }

        url = properties.getProperty("db.url");
        user = properties.getProperty("db.user");
        password = properties.getProperty("db.password");
    }

    /**
     * Додає книгу до бази даних.
     */
    public void insertBook(Book book, int quantity)
            throws SQLException {

        String sql = "INSERT INTO books "
                + "(type, title, author, year, price, category, quantity, "
                + "file_format, file_size_mb, pages, cover_type, "
                + "duration_minutes, narrator, subject, grade_level) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(
                url, user, password);

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String type = "BOOK";

            statement.setNull(8, Types.VARCHAR);
            statement.setNull(9, Types.DOUBLE);
            statement.setNull(10, Types.INTEGER);
            statement.setNull(11, Types.VARCHAR);
            statement.setNull(12, Types.INTEGER);
            statement.setNull(13, Types.VARCHAR);
            statement.setNull(14, Types.VARCHAR);
            statement.setNull(15, Types.INTEGER);

            if (book instanceof EBook) {
                EBook ebook = (EBook) book;
                type = "EBOOK";

                statement.setString(8, ebook.getFileFormat());
                statement.setDouble(9, ebook.getFileSizeMb());

            } else if (book instanceof PaperBook) {
                PaperBook paperBook = (PaperBook) book;
                type = "PAPERBOOK";

                statement.setInt(10, paperBook.getPages());
                statement.setString(11, paperBook.getCoverType());

            } else if (book instanceof AudioBook) {
                AudioBook audioBook = (AudioBook) book;
                type = "AUDIOBOOK";

                statement.setInt(12, audioBook.getDurationMinutes());
                statement.setString(13, audioBook.getNarrator());

            } else if (book instanceof TextBook) {
                TextBook textBook = (TextBook) book;
                type = "TEXTBOOK";

                statement.setString(14, textBook.getSubject());
                statement.setInt(15, textBook.getGradeLevel());
            }

            statement.setString(1, type);
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setInt(4, book.getYear());
            statement.setDouble(5, book.getPrice());
            statement.setString(6, book.getCategory().name());
            statement.setInt(7, quantity);

            statement.executeUpdate();
        }
    }
}
