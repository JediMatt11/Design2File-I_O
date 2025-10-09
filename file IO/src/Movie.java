import java.io.Serializable;
/**
 * Child class of MediaItem representing a movie
 * has director, year, and runtimeMinutes attributes
 * summary method overrides the MediaItem method, and returns comma seperated values of movie information
 */
public class Movie extends MediaItem implements Serializable
{
    private String director;
    private int year;
    private int runtimeMinutes;
    public Movie(int initId, String initTitle, String initDirector, int initYear, int initRuntimeMinutes)
    {
        super(initId, initTitle);
        director = initDirector;
        year = initYear;
        runtimeMinutes = initRuntimeMinutes;
    }

    /**
     *defines a string representing a movie and returns it
     * @return movie information in csv format
     */
    @Override
    public String summary()
    {
        String summaryStr = "Movie,MV-";
        summaryStr += getId() + ",";
        summaryStr += getTitle() + ",";
        summaryStr += director + ",";
        summaryStr += year + ",";
        summaryStr += runtimeMinutes;
        return summaryStr;
    }

    public String getDirector()
    {
        return director;
    }

    public void setDirector(String newDirector)
    {
        if (!newDirector.isEmpty())
        {
            director = newDirector;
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

    public int getRuntimeMinutes()
    {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int newRuntimeMinutes)
    {
        if (newRuntimeMinutes > 0)
        {
            runtimeMinutes = newRuntimeMinutes;
        }
    }
}
