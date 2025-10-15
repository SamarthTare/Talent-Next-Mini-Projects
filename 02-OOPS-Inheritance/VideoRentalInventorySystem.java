import java.util.Scanner;

/**
 * The Video class represents a single video in the inventory.
 */
class Video {
    String videoName;
    boolean checkout; // false = in store, true = checked out
    int rating;

    // Constructor to initialize a new video
    public Video(String name) {
        this.videoName = name;
        this.checkout = false; // A new video is always in the store
        this.rating = 0;       // No rating initially
    }

    // Returns the name of the video
    public String getName() {
        return videoName;
    }

    // Marks the video as checked out
    public void doCheckout() {
        this.checkout = true;
    }

    // Marks the video as returned
    public void doReturn() {
        this.checkout = false;
    }

    // Receives and sets a new rating for the video
    public void receiveRating(int rating) {
        this.rating = rating;
    }

    // Returns the current rating of the video
    public int getRating() {
        return rating;
    }

    // Returns the checkout status of the video
    public boolean getCheckout() {
        return checkout;
    }
}

/**
 * The VideoStore class manages the collection of videos.
 */
class VideoStore {
    Video[] store; // Array to hold the videos
    private int videoCount; // To track the number of videos currently in the store

    // Constructor
    public VideoStore() {
        // Initialize the inventory with a capacity for 10 videos
        this.store = new Video[10]; 
        this.videoCount = 0;
    }

    // Adds a new video to the store's inventory
    public void addVideo(String name) {
        if (videoCount < store.length) {
            store[videoCount] = new Video(name);
            videoCount++;
            System.out.println("Video \"" + name + "\" added successfully.");
        } else {
            System.out.println("Error: The inventory is full. Cannot add more videos.");
        }
    }

    // Helper method to find a video by its name
    private Video findVideo(String name) {
        for (int i = 0; i < videoCount; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                return store[i];
            }
        }
        return null; // Return null if no video with that name is found
    }



    // Checks out a video from the store
    public void doCheckout(String name) {
        Video video = findVideo(name);
        if (video != null) {
            video.doCheckout();
            System.out.println("Video \"" + name + "\" checked out successfully.");
        } else {
            System.out.println("Error: Video not found.");
        }
    }

    // Returns a video to the store
    public void doReturn(String name) {
        Video video = findVideo(name);
        if (video != null) {
            video.doReturn();
            System.out.println("Video \"" + name + "\" returned successfully.");
        } else {
            System.out.println("Error: Video not found.");
        }
    }

    // Sets a rating for a specific video
    public void receiveRating(String name, int rating) {
        Video video = findVideo(name);
        if (video != null) {
            video.receiveRating(rating);
            System.out.println("Rating \"" + rating + "\" has been mapped to the Video \"" + name + "\".");
        } else {
            System.out.println("Error: Video not found.");
        }
    }

    // Lists all the videos in the inventory
    public void listInventory() {
        if (videoCount == 0) {
            System.out.println("The inventory is currently empty.");
            return;
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-20s | %-15s | %-10s%n", "Video Name", "Checkout Status", "Rating");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < videoCount; i++) {
            System.out.printf("%-20s | %-15s | %-10d%n",
                store[i].getName(),
                store[i].getCheckout() ? "Checked Out" : "In Stock",
                store[i].getRating());
        }
        System.out.println("--------------------------------------------------------");
    }
}

/**
 * The VideoLauncher class contains the main method to run the application.
 */
public class VideoLauncher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VideoStore myVideoStore = new VideoStore();

        while (true) {
            System.out.println("\nMAIN MENU");
            System.out.println("=========");
            System.out.println("1. Add Videos");
            System.out.println("2. Check Out Video");
            System.out.println("3. Return Video");
            System.out.println("4. Receive Rating");
            System.out.println("5. List Inventory");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1..6): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter the name of the video you want to add: ");
                    String nameToAdd = scanner.nextLine();
                    myVideoStore.addVideo(nameToAdd);
                    break;
                case 2:
                    System.out.print("Enter the name of the video you want to check out: ");
                    String nameToCheckout = scanner.nextLine();
                    myVideoStore.doCheckout(nameToCheckout);
                    break;
                case 3:
                    System.out.print("Enter the name of the video you want to return: ");
                    String nameToReturn = scanner.nextLine();
                    myVideoStore.doReturn(nameToReturn);
                    break;
                case 4:
                    System.out.print("Enter the name of the video you want to rate: ");
                    String nameToRate = scanner.nextLine();
                    System.out.print("Enter the rating for this video (1-10): ");
                    int rating = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    myVideoStore.receiveRating(nameToRate, rating);
                    break;
                case 5:
                    myVideoStore.listInventory();
                    break;
                case 6:
                    System.out.println("Exiting...!! Thanks for using the application.");
                    scanner.close();
                    return; // or System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    break;
            }
        }
    }
}
