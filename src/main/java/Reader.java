import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reader
{
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Reader(String nameValue)
    {
        name = nameValue;
    }

    public String getName()
    {
        return name;
    }

    public List<Book> getBorrowedBooks()
    {
        return borrowedBooks;
    }

    public void takeBook(Book book)
    {
        if (!book.isAvailable())
        {
            throw new IllegalStateException("Книга недоступна");
        }
        borrowedBooks.add(book);
        book.setAvailable(false);
    }

    public void returnBook(Book book)
    {
        if (borrowedBooks.remove(book))
        {
            book.setAvailable(true);
        }
    }

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof Reader))
        {
            return false;
        }
        Reader other = (Reader) object;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(name);
    }
}