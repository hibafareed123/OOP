import java.util.Date;

class Person {
    String name;
    String address;
    String phone;
    String email;

    Person(String name, String address, String phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}

class Student extends Person {
    String status; // Freshman, Sophomore, Junior, Senior

    Student(String name, String address, String phone, String email, String status) {
        super(name, address, phone, email);
        this.status = status;
    }

    void display() {
        super.display();
        System.out.println("Status: " + status);
    }
}

class Employee extends Person {
    String office;
    double salary;
    Date dateHired;

    Employee(String name, String address, String phone, String email, String office, double salary, Date dateHired) {
        super(name, address, phone, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }

    void display() {
        super.display();
        System.out.println("Office: " + office);
        System.out.println("Salary: " + salary);
        System.out.println("Date Hired: " + dateHired);
    }
}

class Faculty extends Employee {
    String officeHours;
    String rank; // Lecturer, Assistant Professor etc.

    Faculty(String name, String address, String phone, String email, String office, double salary, Date dateHired, String officeHours, String rank) {
        super(name, address, phone, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    void display() {
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}

class Staff extends Employee {
    String title;

    Staff(String name, String address, String phone, String email, String office, double salary, Date dateHired, String title) {
        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }

    void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}

public class Runner {
    public static void main(String[] args) {
        Date d1 = new Date();

        Student s1 = new Student("Humna Fareed", "Lahore", "03274645287", "humna@gmail.com", "Junior");
        Faculty f1 = new Faculty("Ali Raza", "Lahore", "0300123456", "ali@gmail.com", "Room 101", 85000, d1, "9am - 2pm", "Lecturer");
        Staff st1 = new Staff("Ahmed Khan", "Lahore", "0333123456", "ahmed@gmail.com", "Room 5", 45000, d1, "Clerk");

        System.out.println("--- Student ---");
        s1.display();
        System.out.println("\n--- Faculty ---");
        f1.display();
        System.out.println("\n--- Staff ---");
        st1.display();
    }
}