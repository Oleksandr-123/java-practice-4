/**
 * Клас навчальної книги.
 */
public class TextBook extends Book {

    private String subject;
    private int gradeLevel;

    /**
     * Створює навчальну книгу.
     */
    public TextBook(String title, String author, int year, double price,
                    BookCategory category, String subject, int gradeLevel) {
        super(title, author, year, price, category);

        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Предмет не може бути порожнім.");
        }

        if (gradeLevel <= 0) {
            throw new IllegalArgumentException("Клас навчання повинен бути більшим за нуль.");
        }

        this.subject = subject;
        this.gradeLevel = gradeLevel;
    }

    public String getSubject() {
        return subject;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    /** Повертає текстове представлення навчальної книги. */
    @Override
    public String toString() {
        return "TextBook{" + super.toString() +
                ", subject='" + subject +
                "', gradeLevel=" + gradeLevel + "}";
    }
}