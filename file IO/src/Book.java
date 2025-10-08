public class Book extends MediaItem
{
    private String author;
    private int year;
    private int pageCount;
    public Book(String initTitle, String initAuthor, int initYear, int initPageCount)
    {
        super(initTitle);
        author = initAuthor;
        year = initYear;
        pageCount = initPageCount;
    }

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
