/**
 * Клас аудіокниги.
 */
public class AudioBook extends Book {

    private int durationMinutes;
    private String narrator;

    /**
     * Створює аудіокнигу.
     */
    public AudioBook(String title, String author, int year, double price,
                     BookCategory category, int durationMinutes, String narrator) {
        super(title, author, year, price, category);

        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Тривалість повинна бути більшою за нуль.");
        }

        if (narrator == null || narrator.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я диктора не може бути порожнім.");
        }

        this.durationMinutes = durationMinutes;
        this.narrator = narrator;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNarrator() {
        return narrator;
    }

    /** Повертає текстове представлення аудіокниги. */
    @Override
    public String toString() {
        return "AudioBook{" + super.toString() +
                ", durationMinutes=" + durationMinutes +
                ", narrator='" + narrator + "'}";
    }
}