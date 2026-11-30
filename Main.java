import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            choice = readInt("Enter your choice: ", 1, 6);

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Thank you! Bye.");
                    break;
            }
        } while (choice != 6);
    }

    // keeps asking until the user types a number inside the given range
    static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number only.");
            }
        }
    }

    static int readId(String message) {
        return readInt(message, 1, Integer.MAX_VALUE);
    }

    static int readAge(String message) {
        return readInt(message, 1, 100);
    }

    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String text = sc.nextLine().trim();
            if (text.isEmpty() || text.contains(",")) {
                System.out.println("Value cannot be empty or contain a comma.");
            } else {
                return text;
            }
        }
    }

    static void addStudent() {
        int id = readId("Enter ID (positive number): ");
        if (service.findById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        String name = readText("Enter name: ");
        int age = readAge("Enter age (1-100): ");
        String course = readText("Enter course: ");

        if (service.addStudent(new Student(id, name, age, course))) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Could not save the student. Nothing was changed.");
        }
    }

    static void viewStudents() {
        List<Student> list = service.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println(String.format("%-5s %-20s %-5s %-15s", "ID", "Name", "Age", "Course"));
        System.out.println("---------------------------------------------------");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        int id = readId("Enter ID to search: ");
        Student s = service.findById(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(s);
        }
    }

    static void updateStudent() {
        int id = readId("Enter ID to update: ");
        if (service.findById(id) == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readText("Enter new name: ");
        int age = readAge("Enter new age (1-100): ");
        String course = readText("Enter new course: ");

        if (service.updateStudent(id, name, age, course)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Could not save the update. Old data is kept.");
        }
    }

    static void deleteStudent() {
        int id = readId("Enter ID to delete: ");
        if (service.findById(id) == null) {
            System.out.println("Student not found.");
        } else if (service.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Could not save the change. Student was not deleted.");
        }
    }
}
