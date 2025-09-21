import java.util.*;

class Book implements Comparable<Book> {
    private int id;
    private int year;
    private String title;

    // Constructor without parameters
    public Book() {
        this.id = 0;
        this.title = "";
        this.year = 0;
    }

    // Constructor with parameters
    public Book(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void print() {
        System.out.println("Book[ id=" + id + ", title=" + title + ", year=" + year + "]");
    }

    @Override
    public int compareTo(Book other) {
        return Integer.compare(this.id, other.id);
    }
}

class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void displayBooks() {
        for (Book b : books) {
            b.print();
        }
    }

    public List<Book> uniqueBooks() {
        Map<Integer, Book> map = new HashMap<>();
        for (Book b : books) {
            map.put(b.getId(), b);
        }
        return new ArrayList<>(map.values());
    }

    public Book searchById(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public void updateBook(int id, String newTitle, int newYear) {
        Book b = searchById(id);
        if (b != null) {
            b.setTitle(newTitle);
            b.setYear(newYear);
        }
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
    }

    public void sortByTitle() {
        books.sort(Comparator.comparing(Book::getTitle));
    }

    public void sortByYear() {
        books.sort(Comparator.comparingInt(Book::getYear));
    }

    public void sortById() {
        books.sort(Comparator.naturalOrder());
    }
}

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book(1, "java basics", 2020));
        lib.addBook(new Book(2, "java primer", 2018));
        lib.addBook(new Book(3, "data structures", 2022));
        lib.addBook(new Book(4, "java primer", 2018));

        System.out.println("All books:");
        lib.displayBooks();

        System.out.println("\nUnique books:");
        for (Book b : lib.uniqueBooks()) {
            b.print();
        }

        System.out.println("\nSearch for id = 3:");
        Book book = lib.searchById(3);
        if (book != null) {
            book.print();
        }

        lib.updateBook(1, "advanced java", 2021);
        System.out.println("\nAfter update:");
        lib.displayBooks();

        lib.deleteBook(2);
        System.out.println("\nAfter deletion:");
        lib.displayBooks();

        Queue<String> q = new LinkedList<>();
        q.add("van");
        q.add("sam");
        q.add("man");
        System.out.println("\nQueue front: " + q.peek());
        q.poll();
        System.out.println("After serving one, new front: " + q.peek());

        Deque<String> dq = new ArrayDeque<>();
        dq.push("front person");
        dq.push("back person");
        System.out.println("\nDeque: " + String.join(", ", dq));

        lib.sortByTitle();
        System.out.println("\nSorted by title:");
        lib.displayBooks();

        lib.sortByYear();
        System.out.println("\nSorted by year:");
        lib.displayBooks();

        lib.sortById();
        System.out.println("\nSorted by id:");
        lib.displayBooks();
    }
}