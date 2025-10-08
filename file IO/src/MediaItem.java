public abstract class MediaItem {
    private static int id = 0;
    private String title;

    public MediaItem(String initTitle)
    {
        id++;
        title = initTitle;
    }

    public String summary()
    {
        return "";
    }

    public int getId()
    {
        return id;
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
