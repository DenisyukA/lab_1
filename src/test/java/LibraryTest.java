import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LibraryTest {

    @Test
    void addTest() {
        Library library = new Library();
        Book book = new Book("Тіні забутих предків", "Михайло Коцюбинський");

        library.addBook(book);

        Assertions.assertEquals(1, library.getBooks().size());
    }

    @Test
    void statusTest() {
        Book book = new Book("Java Programming", "John Smith");

        Assertions.assertTrue(book.isAvailable());
    }

    @Test
    void readerTest() {
        Reader reader = new Reader("Артем");

        Assertions.assertEquals("Артем", reader.getName());
    }

    @Test
    void takeTest() {
        // Змінено Вадима на Дениса
        Reader reader = new Reader("Денис");
        Book book = new Book("Мартіна Ідена", "Джек Лондон");

        reader.takeBook(book);

        Assertions.assertFalse(book.isAvailable());
    }

    @Test
    void returnTest() {
        Reader reader = new Reader("Денис");
        Book book = new Book("Мартіна Ідена", "Джек Лондон");

        reader.takeBook(book);
        reader.returnBook(book);

        Assertions.assertTrue(book.isAvailable());
    }

    @Test
    void listTest() {
        Reader reader = new Reader("Денис");
        Book book = new Book("Мартіна Ідена", "Джек Лондон");

        reader.takeBook(book);

        Assertions.assertEquals(1, reader.getBorrowedBooks().size());
    }

    @Test
    void libraryTest() {
        Library library = new Library();
        Reader r1 = new Reader("Максим");
        Reader r2 = new Reader("Олена");

        library.addReader(r1);
        library.addReader(r2);

        Assertions.assertEquals(2, library.getReaders().size());
    }

    @Test
    void equalsTest() {
        Book b1 = new Book("Sample Title", "Sample Author");
        Book b2 = new Book("Sample Title", "Sample Author");

        Assertions.assertEquals(b1, b2);
    }

    @Test
    void errorTest() {
        Reader r1 = new Reader("User 1");
        Reader r2 = new Reader("User 2");
        Book book = new Book("Title", "Author");

        r1.takeBook(book);

        Assertions.assertThrows(IllegalStateException.class, () -> {
            r2.takeBook(book);
        });
    }

    @Test
    void testSaveWithMock() throws java.io.IOException {
        class LibraryMock extends Library {
            public boolean isSaved = false;

            @Override
            public void save(String path) {
                this.isSaved = true;
            }
        }
        LibraryMock mock = new LibraryMock();

        mock.save("test_output.json");

        Assertions.assertTrue(mock.isSaved);
    }
}