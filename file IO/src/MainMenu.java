import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainMenu
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        ArrayList<MediaItem> items = new ArrayList<>();
        String fileName = "catalog.csv";
        System.out.println("Current file contents:");
        Load(fileName);
        System.out.println("Please select an option: " + getMenuOptions());
        int option = scanner.nextInt();
        while (option != 0)
        {
            switch (option)
            {
                case 1:
                    Load(fileName);
                    break;
                case 2:
                    System.out.println("Please enter item type: ");
                    String type = scanner.next();
                    switch (type.toLowerCase())
                    {
                        case "book":
                            System.out.println("Please enter book title: ");
                            String bookTitle = scanner.next();
                            System.out.println("Please enter book author: ");
                            String author = scanner.next();
                            System.out.println("Please enter book year: ");
                            int bookYear = scanner.nextInt();
                            System.out.println("Please enter book page count: ");
                            int pageCount = scanner.nextInt();
                            Book newBook = new Book(bookTitle, author, bookYear, pageCount);
                            items.add(newBook);
                            break;
                        case "movie":
                            System.out.println("Please enter movie title: ");
                            String movieTitle = scanner.next();
                            System.out.println("Please enter movie director: ");
                            String director = scanner.next();
                            System.out.println("Please enter movie year: ");
                            int movieYear = scanner.nextInt();
                            System.out.println("Please enter movie runtime minutes: ");
                            int runtimeMinutes = scanner.nextInt();
                            Movie newMovie = new Movie(movieTitle, director, movieYear, runtimeMinutes);
                            items.add(newMovie);
                            break;
                        case "album":
                            System.out.println("Please enter album title: ");
                            String albumTitle = scanner.next();
                            System.out.println("Please enter album artist: ");
                            String artist = scanner.next();
                            System.out.println("Please enter album year: ");
                            int albumYear = scanner.nextInt();
                            System.out.println("Please enter album track count: ");
                            int trackCount = scanner.nextInt();
                            Album newAlbum = new Album(albumTitle, artist, albumYear, trackCount);
                            items.add(newAlbum);
                            break;
                        default:
                            break;
                    }
                    break;
            }
        }
        System.out.println("Successfully quit.");
    }

    public static String getMenuOptions()
    {
        return "1: List all\n2: Add item\n3: Save\n4: Export\n0: Exit";
    }

    public static void Load(String fileName)
    {
        ArrayList<MediaItem> m = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(fileName)))
        {
            String item = br.readLine();
            while (item != null)
            {
                String[] splits = item.split(",");
                MediaItem curMediaItem;
                switch (splits[0])
                {
                    case "Book":
                        curMediaItem = new Book(splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
                        m.add(curMediaItem);
                        break;
                    case "Movie":
                        curMediaItem = new Movie(splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
                        m.add(curMediaItem);
                        break;
                    case "Album":
                        curMediaItem = new Album(splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
                        m.add(curMediaItem);
                        break;
                    default:
                        break;
                }
                item = br.readLine();
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
        for (MediaItem mi : m)
        {
            System.out.println(mi.summary());
        }
    }
}
