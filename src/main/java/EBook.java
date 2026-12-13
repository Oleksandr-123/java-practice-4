/**
 * Клас електронної книги.
 */
public class EBook extends Book {

    private String fileFormat;
    private double fileSizeMb;

    /**
     * Створює електронну книгу.
     */
    public EBook(String title, String author, int year, double price,
                 BookCategory category, String fileFormat, double fileSizeMb) {
        super(title, author, year, price, category);

        if (fileFormat == null || fileFormat.trim().isEmpty()) {
            throw new IllegalArgumentException("Формат файлу не може бути порожнім.");
        }

        if (!Double.isFinite(fileSizeMb) || fileSizeMb <= 0) {
            throw new IllegalArgumentException("Розмір файлу повинен бути більшим за нуль.");
        }

        this.fileFormat = fileFormat;
        this.fileSizeMb = fileSizeMb;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public double getFileSizeMb() {
        return fileSizeMb;
    }

    /** Повертає текстове представлення електронної книги. */
    @Override
    public String toString() {
        return "EBook{" + super.toString() +
                ", fileFormat='" + fileFormat +
                "', fileSizeMb=" + fileSizeMb + "}";
    }
}   