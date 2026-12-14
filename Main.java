
// Base Class
class Computer {

    int wordsize;
    int memorysize;
    int storagesize;
    int speed;

    // Default Constructor
    Computer() {
        wordsize = 0;
        memorysize = 0;
        storagesize = 0;
        speed = 0;
    }

    // Parameterized Constructor
    Computer(int w, int m, int s, int sp) {
        wordsize = w;
        memorysize = m;
        storagesize = s;
        speed = sp;
    }

    // Display Function
    void display() {
        System.out.println("Word Size: " + wordsize + " bits");
        System.out.println("Memory Size: " + memorysize + " MB");
        System.out.println("Storage Size: " + storagesize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

// Derived Class
class Laptop extends Computer {

    double length;
    double width;
    double height;
    double weight;

    // Default Constructor
    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    }

    // Parameterized Constructor
    Laptop(int w, int m, int s, int sp,
           double l, double wi, double h, double wt) {

        super(w, m, s, sp);

        length = l;
        width = wi;
        height = h;
        weight = wt;
    }

    // Display Function
    void display() {
        super.display();

        System.out.println("Length: " + length + " cm");
        System.out.println("Width: " + width + " cm");
        System.out.println("Height: " + height + " cm");
        System.out.println("Weight: " + weight + " kg");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        // Creating Computer Object
        Computer c = new Computer(32, 8192, 512000, 3000);

        System.out.println("----- Computer Details -----");
        c.display();

        // Creating Laptop Object
        Laptop l = new Laptop(64, 16384, 1024000, 4000,
                35.5, 24.0, 2.0, 1.8);

        System.out.println("\n----- Laptop Details -----");
        l.display();
    }
}
