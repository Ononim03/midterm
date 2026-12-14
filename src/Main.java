import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.add(new Book("001", "Анна Каренина", "Лев Толстой", 1878, 864));
        library.add(new Book("002", "Преступление и наказание", "Фёдор Достоевский", 1866, 608));
        library.add(new Book("003", "Война и мир", "Лев Толстой", 1869, 1300));
        library.add(new Book("004", "Братья Карамазовы", "Фёдор Достоевский", 1880, 832));
        library.add(new Book("005", "Капитанская дочка", "Александр Пушкин", 1836, 160));

        List<Book> copy = library.getAll();
        System.out.println("Все книги: " + copy);
        copy.clear();
        System.out.println("После очистки копии осталось книг: " + library.getAll().size());
        System.out.println("Поиск 001: " + library.findByIsbn("001"));
        System.out.println("Книги Льва Толстого по годам: " + library.titlesByAuthor("Лев Толстой"));
        library.groupByAuthor().forEach((author, books) ->
                System.out.println(author + ": " + books));

        try {
            library.add(new Book("006", "Евгений Онегин", "Александр Пушкин", 1833, 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }
        try {
            library.add(new Book("001", "Анна Каренина", "Лев Толстой", 1878, 864));
        } catch (IllegalArgumentException e) {
            System.out.println("Дубликат: " + e.getMessage());
        }

        System.out.println("Удаление 002: " + library.remove("002"));
        System.out.println("Повторное удаление: " + library.remove("002"));
        System.out.println("Поиск после удаления: " + library.findByIsbn("002"));
    }
}
