import java.io.Serializable;
/**
 * Child class of MediaItem representing an Album
 * has artist, year, and trackCount attributes
 * summary method overrides the MediaItem method, and returns comma seperated values of album information
 */
public class Album extends MediaItem implements Serializable
{
    private String artist;
    private int year;
    private int trackCount;
    public Album(int initId, String initTitle, String initArtist, int initYear, int initTrackCount)
    {
        super(initId, initTitle);
        artist = initArtist;
        year = initYear;
        trackCount = initTrackCount;
    }

    /**
     *defines a string representing an album and returns it
     * @return album information in csv format
     */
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
