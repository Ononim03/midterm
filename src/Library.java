import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private final Map<String, Book> books = new LinkedHashMap<>();

    public void add(Book x) {
        if (books.putIfAbsent(x.getIsbn(), x) != null) {
            throw new IllegalArgumentException("Уже есть книга с ISBN " + x.getIsbn());
        }
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    public boolean remove(String isbn) {
        return books.remove(isbn) != null;
    }

    public List<Book> getAll() {
        return new ArrayList<>(books.values());
    }

    public List<String> titlesByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor().equals(author))
                .sorted(Comparator.comparingInt(Book::getYear))
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    public Map<String, List<Book>> groupByAuthor() {
        return books.values().stream()
                .collect(Collectors.groupingBy(Book::getAuthor));
    }
}
