import java.util.ArrayList;
import java.util.Scanner;

public class student {
    int id;
    String name;
    String course;
    double marks;

    // Constructor
    student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Display student details
    void display() {
        System.out.println("ID: " + id + " | Name: " + name +
                " | Course: " + course + " | Marks: " + marks);
    }

    // Main method
    public static void main(String[] args) {
        ArrayList<student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // ===== Default Students =====
        list.add(new student(101, "Ravi", "Java", 85.5));
        list.add(new student(102, "Priya", "Python", 90.0));
        list.add(new student(103, "Arjun", "C++", 75.0));
        list.add(new student(104, "Sneha", "HTML", 88.5));
        list.add(new student(105, "Kiran", "JavaScript", 70.0));

        int choice;
        do {
            System.out.println("\n--- Student Details Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    list.add(new student(id, name, course, marks));
                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        System.out.println("\n--- All Students ---");
                        for (student s : list) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();
                    boolean found = false;
                    for (student s : list) {
                        if (s.id == sid) {
                            s.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student not found!");
                    break;

                case 4:
                    System.out.println("Exiting... Bye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}