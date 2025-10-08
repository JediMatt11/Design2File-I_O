public class Movie extends MediaItem
{
    private String director;
    private int year;
    private int runtimeMinutes;
    public Movie(String initTitle, String initDirector, int initYear, int initRuntimeMinutes)
    {
        super(initTitle);
        director = initDirector;
        year = initYear;
        runtimeMinutes = initRuntimeMinutes;
    }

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
