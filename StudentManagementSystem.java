import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, marks));
                    System.out.println("✅ Student added successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("❌ No students to display.");
                    } else {
                        System.out.println("--- Student Records ---");
                        for (Student s : students) {
                            System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Marks: " + s.getMarks());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    boolean updated = false;
                    for (Student s : students) {
                        if (s.getId() == updateId) {
                            System.out.print("Enter new name: ");
                            s.setName(sc.nextLine());

                            System.out.print("Enter new marks: ");
                            s.setMarks(sc.nextDouble());

                            System.out.println("✅ Student updated successfully.");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    boolean deleted = false;
                    for (Student s : students) {
                        if (s.getId() == deleteId) {
                            students.remove(s);
                            System.out.println("✅ Student deleted.");
                            deleted = true;
                            break;
                        }
                    }
                    if (!deleted) {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID or Name to search: ");
                    String input = sc.nextLine();
                    boolean found = false;
                    for (Student s : students) {
                        if (String.valueOf(s.getId()).equals(input) || s.getName().equalsIgnoreCase(input)) {
                            System.out.println("✔ Found: ID: " + s.getId() + ", Name: " + s.getName() + ", Marks: " + s.getMarks());
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("❌ Student not found.");
                    }
                    break;

                case 6:
                    System.out.println("🚪 Exiting program. Goodbye!");
                    return;

                default:
                    System.out.println("❗ Invalid choice. Try again.");
            }
        }
    }
}
