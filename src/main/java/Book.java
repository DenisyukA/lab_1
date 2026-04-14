import java.util.Objects;

public class Book
{
    private String title;
    private String author;
    private boolean available;

    public Book(String titleValue, String authorValue)
    {
        title = titleValue;
        author = authorValue;
        available = true;
    }

    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    public boolean isAvailable()
    {
        return available;
    }

    public void setAvailable(boolean value)
    {
        available = value;
    }

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof Book))
        {
            return false;
        }
        Book other = (Book) object;
        return Objects.equals(title, other.title) &&
                Objects.equals(author, other.author);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(title, author);
    }
}