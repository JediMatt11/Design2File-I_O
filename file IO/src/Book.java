import java.io.Serializable;

/**
 * Child class of MediaItem representing a book
 * has author, year, and pageCount attributes
 * summary method overrides the MediaItem method, and returns comma seperated values of book information
 */
public class Book extends MediaItem implements Serializable
{
    private String author;
    private int year;
    private int pageCount;
    public Book(int initId, String initTitle, String initAuthor, int initYear, int initPageCount)
    {
        super(initId, initTitle);
        author = initAuthor;
        year = initYear;
        pageCount = initPageCount;
    }

    /**
     *defines a string representing a book and returns it
     * @return book information in csv format
     */
    @Override
    public String summary()
    {
        String summaryStr = "Book,BK-";
        summaryStr += getId() + ",";
        summaryStr += getTitle() + ",";
        summaryStr += author + ",";
        summaryStr += year + ",";
        summaryStr += pageCount;
        return summaryStr;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String newAuthor)
    {
        if (!newAuthor.isEmpty())
        {
            author = newAuthor;
        }
    }

    public int getYear()
    {
        return year;
    }

    public void setYear(int newYear)
    {
        if (newYear >= 0)
        {
            year = newYear;
        }
    }

    public int getPageCount()
    {
        return pageCount;
    }

    public void setPageCount(int newPageCount)
    {
        if (newPageCount > 0)
        {
            pageCount = newPageCount;
        }
    }
}
