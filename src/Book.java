public final class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        this.isbn = requireText(isbn, "ISBN");
        this.title = requireText(title, "Название");
        this.author = requireText(author, "Автор");
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год издания должен быть от 1450 до 2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть положительным");
        }
        this.year = year;
        this.pages = pages;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Заполните поле:" + field);
        }
        return value;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Book && isbn.equals(((Book) other).isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {
        return "<" + title + "> (" + year + ")";
    }
}
