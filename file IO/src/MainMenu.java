/*
GitHub repository link:   https://github.com/JediMatt11/Design2File-I_O
 */


import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * This main class takes user input about media items, and allows users to interact with a menu
 * it creates a csv and bin file, saves/loads data about the items in the csv file, and allows for bin file exporting
 * users can list, add, and save media items as well as exporting to a bin file
 * it allows for multiple menu actions before the user exits the program
 */
public class MainMenu
{
    /**
     *does menu functionality
     *stores all current media items in an arraylist before they get saved to files
     */
    public static void main(String[] args)
    {
        int uniqueIDs = 1;
        Scanner scanner = new Scanner(System.in);
        ArrayList<MediaItem> items = new ArrayList<>();
        String fileName = "catalog.csv";
        File file = new File(fileName);
        createFile(file);
        String binFileName = "catalog.bin";
        File binFile = new File(binFileName);
        createFile(binFile);
        System.out.println("Current file contents:");
        Load(fileName);
        System.out.println("Please select an option:\n" + getMenuOptions());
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
                            scanner.nextLine();
                            String bookTitle = scanner.nextLine();
                            System.out.println("Please enter book author: ");
                            String author = scanner.nextLine();
                            System.out.println("Please enter book year: ");
                            int bookYear = scanner.nextInt();
                            System.out.println("Please enter book page count: ");
                            int pageCount = scanner.nextInt();
                            Book newBook = new Book(uniqueIDs, bookTitle, author, bookYear, pageCount);
                            items.add(newBook);
                            uniqueIDs++;
                            break;
                        case "movie":
                            System.out.println("Please enter movie title: ");
                            scanner.nextLine();
                            String movieTitle = scanner.nextLine();
                            System.out.println("Please enter movie director: ");
                            String director = scanner.nextLine();
                            System.out.println("Please enter movie year: ");
                            int movieYear = scanner.nextInt();
                            System.out.println("Please enter movie runtime minutes: ");
                            int runtimeMinutes = scanner.nextInt();
                            Movie newMovie = new Movie(uniqueIDs, movieTitle, director, movieYear, runtimeMinutes);
                            items.add(newMovie);
                            uniqueIDs++;
                            break;
                        case "album":
                            System.out.println("Please enter album title: ");
                            scanner.nextLine();
                            String albumTitle = scanner.nextLine();
                            System.out.println("Please enter album artist: ");
                            String artist = scanner.nextLine();
                            System.out.println("Please enter album year: ");
                            int albumYear = scanner.nextInt();
                            System.out.println("Please enter album track count: ");
                            int trackCount = scanner.nextInt();
                            Album newAlbum = new Album(uniqueIDs, albumTitle, artist, albumYear, trackCount);
                            items.add(newAlbum);
                            uniqueIDs++;
                            break;
                        default:
                            System.out.println("Invalid media type, try again");
                            break;
                    }
                    break;
                case 3:
                    Save(fileName, items);
                    break;
                case 4:
                    BinaryExport(binFileName, items);
                    break;
            }
            System.out.println("Please select an option:\n" + getMenuOptions());
            option = scanner.nextInt();
        }
        System.out.println("Successfully quit.");
    }

    /**
     * @return a description of menu options
     */
    public static String getMenuOptions()
    {
        return "1: List all\n2: Add item\n3: Save\n4: Export\n0: Exit";
    }

    /**
     * reads values from the csv file and prints each item's summary method using polymorphism
     * @param fileName
     */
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
                        curMediaItem = new Book(Integer.parseInt(splits[1].substring(splits[1].length()-1)), splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
                        m.add(curMediaItem);
                        break;
                    case "Movie":
                        curMediaItem = new Movie(Integer.parseInt(splits[1].substring(splits[1].length()-1)), splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
                        m.add(curMediaItem);
                        break;
                    case "Album":
                        curMediaItem = new Album(Integer.parseInt(splits[1].substring(splits[1].length()-1)), splits[2], splits[3], Integer.parseInt(splits[4]), Integer.parseInt(splits[5]));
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

    /**
     * writes values to the csv file from the main arraylist of MediaItems
     * @param fileName
     * @param m
     */
    public static void Save(String fileName, ArrayList<MediaItem> m)
    {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter( new FileWriter(fileName))))
        {
            for (MediaItem mi : m)
            {
                pw.write(mi.summary() + "\n");
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    /**
     * stores object data in a bin file
     * @param binFileName
     * @param m
     */
    public static void BinaryExport(String binFileName, ArrayList<MediaItem> m)
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(binFileName)))
        {
            for (MediaItem mi : m)
            {
                oos.writeObject(mi);
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    /**
     * creates a file from a File object parameter if it does not exist
     * @param file
     */
    public static void createFile(File file)
    {
        try
        {
            if (!file.createNewFile())
            {
                System.out.println("Already exists");
            }
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
