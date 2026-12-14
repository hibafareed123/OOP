
import java.util.Scanner;

// Parent Class
class Publication {
    String title;
    double price;

    // Set function
    void set(String t, double p) {
        title = t;
        price = p;
    }

    // Get function
    void get(Scanner input) {
        System.out.print("Enter title: ");
        title = input.nextLine();

        System.out.print("Enter price: ");
        price = input.nextDouble();
        input.nextLine();
    }

    // Display function
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}

// Child Class 1
class Book extends Publication {
    int pages;

    // Set function
    void set(String t, double p, int pg) {
        super.set(t, p);
        pages = pg;
    }

    // Get function
    void get(Scanner input) {
        super.get(input);

        System.out.print("Enter number of pages: ");
        pages = input.nextInt();
        input.nextLine();
    }

    // Display function
    void display() {
        super.display();
        System.out.println("Number of Pages: " + pages);
    }
}

// Child Class 2
class Tape extends Publication {
    double playingTime;

    // Set function
    void set(String t, double p, double time) {
        super.set(t, p);
        playingTime = time;
    }

    // Get function
    void get(Scanner input) {
        super.get(input);

        System.out.print("Enter playing time in minutes: ");
        playingTime = input.nextDouble();
        input.nextLine();
    }

    // Display function
    void display() {
        super.display();
        System.out.println("Playing Time: " + playingTime + " minutes");
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Creating Book object
        Book b = new Book();

        System.out.println("Enter Book Details:");
        b.get(input);

        // Creating Tape object
        Tape t = new Tape();

        System.out.println("\nEnter Tape Details:");
        t.get(input);

        // Displaying Book details
        System.out.println("\n--- Book Information ---");
        b.display();

        // Displaying Tape details
        System.out.println("\n--- Tape Information ---");
        t.display();

        input.close();
    }
}
