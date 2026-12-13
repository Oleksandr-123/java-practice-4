/**
 * Клас друкованої книги.
 */
public class PaperBook extends Book {

    private int pages;
    private String coverType;

    /**
     * Створює друковану книгу.
     */
    public PaperBook(String title, String author, int year, double price,
                     BookCategory category, int pages, String coverType) {
        super(title, author, year, price, category);

        if (pages <= 0) {
            throw new IllegalArgumentException("Кількість сторінок повинна бути більшою за нуль.");
        }

        if (coverType == null || coverType.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип обкладинки не може бути порожнім.");
        }

        this.pages = pages;
        this.coverType = coverType;
    }

    public int getPages() {
        return pages;
    }

    public String getCoverType() {
        return coverType;
    }

    /** Повертає текстове представлення друкованої книги. */
    @Override
    public String toString() {
        return "PaperBook{" + super.toString() +
                ", pages=" + pages +
                ", coverType='" + coverType + "'}";
    }
}