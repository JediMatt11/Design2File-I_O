/**
 *Base MediaItem class that includes the base summary abstract method and getters/setters
 */
public abstract class MediaItem {
    private int id;
    private String title;

    public MediaItem(int initId, String initTitle)
    {
        id = initId;
        title = initTitle;
    }

    public abstract String summary();

    public int getId()
    {
        return id;
    }

    public void setId(int newId)
    {
        if (newId > 0)
        {
            id = newId;
        }
    }
    public String getTitle()
    {
        return title;
    }

    public void setTitle(String newTitle)
    {
        if (!newTitle.isEmpty())
        {
            title = newTitle;
        }
    }
}
