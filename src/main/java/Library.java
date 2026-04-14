import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public List<Book> getBooks() { return books; }
    public List<Reader> getReaders() { return readers; }

    public void addBook(Book book) { books.add(book); }
    public void removeBook(Book book) { books.remove(book); }

    public void addReader(Reader reader) { readers.add(reader); }
    public void removeReader(Reader reader) { readers.remove(reader); }

    public void borrowBook(Reader r, Book b) {
        r.takeBook(b);
    }

    public void returnBook(Reader r, Book b) {
        r.returnBook(b);
    }

    public void sortBooksByTitle() {
        books.sort((b1, b2) -> b1.getTitle().compareToIgnoreCase(b2.getTitle()));
    }

    public void save(String filePath) throws IOException {
        sortBooksByTitle();
    
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            gson.toJson(this, writer);
        }
    }

    public static Library load(String filePath) throws IOException {
        Gson gson = new Gson();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            return gson.fromJson(reader, Library.class);
        }
    }
}