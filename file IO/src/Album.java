public class Album extends MediaItem
{
    private String artist;
    private int year;
    private int trackCount;
    public Album(String initTitle, String initArtist, int initYear, int initTrackCount)
    {
        super(initTitle);
        artist = initArtist;
        year = initYear;
        trackCount = initTrackCount;
    }

    @Override
    public String summary()
    {
        String summaryStr = "Album,AL-";
        summaryStr += getId() + ",";
        summaryStr += getTitle() + ",";
        summaryStr += artist + ",";
        summaryStr += year + ",";
        summaryStr += trackCount;
        return summaryStr;
    }

    public String getArtist()
    {
        return artist;
    }

    public void setArtist(String newArtist)
    {
        if (!newArtist.isEmpty())
        {
            artist = newArtist;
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

    public int getTrackCount()
    {
        return trackCount;
    }

    public void setTrackCount(int newTrackCount)
    {
        if (newTrackCount > 0)
        {
            trackCount = newTrackCount;
        }
    }
}
