import java.util.*;

/**
 * Student Record System
 * HITMS University, Hyderabad - Software Engineering, Section Alpha
 * Run this file to start the program.
 */
public class Main {
    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager("data/students.csv");

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ", 0, 6);
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAll(); break;
                case 3: searchByRoll(); break;
                case 4: searchByName(); break;
                case 5: updateStudent(); break;
                case 6: deleteStudent(); break;
                case 0: System.out.println("Goodbye!"); break;
            }
        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n===== STUDENT RECORD SYSTEM =====");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search by roll no");
        System.out.println("4. Search by name");
        System.out.println("5. Update student");
        System.out.println("6. Delete student");
        System.out.println("0. Exit");
    }

    static void printHeader() {
        System.out.println(String.format("%-6s %-12s %-8s %-9s %s", "Roll", "Name", "Section", "Semester", "CGPA"));
        System.out.println("----------------------------------------------");
    }

    static void addStudent() {
        System.out.print("Roll no: ");
        String roll = sc.nextLine().trim();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Section: ");
        String section = sc.nextLine().trim();
        int sem = readInt("Semester (1-8): ", 1, 8);
        double cgpa = readDouble("CGPA (0.0-4.0): ");

        if (roll.isEmpty() || name.isEmpty()) {
            System.out.println("Roll no and name cannot be empty.");
            return;
        }
        if (manager.addStudent(new Student(roll, name, section, sem, cgpa))) {
            System.out.println("Student added.");
        } else {
            System.out.println("This roll no already exists.");
        }
    }

    static void viewAll() {
        ArrayList<Student> list = manager.getAllSorted();
        if (list.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        printHeader();
        for (Student s : list) {
            System.out.println(s);
        }
        System.out.println("Total students: " + list.size());
    }

    static void searchByRoll() {
        System.out.print("Enter roll no: ");
        Student s = manager.findByRoll(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            printHeader();
            System.out.println(s);
        }
    }

    static void searchByName() {
        System.out.print("Enter name (or part of it): ");
        ArrayList<Student> found = manager.searchByName(sc.nextLine().trim());
        if (found.isEmpty()) {
            System.out.println("No match found.");
            return;
        }
        printHeader();
        for (Student s : found) {
            System.out.println(s);
        }
    }

    static void updateStudent() {
        System.out.print("Roll no of student to update: ");
        Student s = manager.findByRoll(sc.nextLine().trim());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Press Enter to keep the old value.");
        System.out.print("Name [" + s.getName() + "]: ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("Section [" + s.getSection() + "]: ");
        String section = sc.nextLine().trim();
        if (!section.isEmpty()) s.setSection(section);

        System.out.print("Semester [" + s.getSemester() + "]: ");
        String sem = sc.nextLine().trim();
        if (!sem.isEmpty()) {
            try {
                int n = Integer.parseInt(sem);
                if (n >= 1 && n <= 8) s.setSemester(n);
                else System.out.println("Invalid semester, kept old one.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, kept old one.");
            }
        }

        System.out.print("CGPA [" + s.getCgpa() + "]: ");
        String cg = sc.nextLine().trim();
        if (!cg.isEmpty()) {
            try {
                double d = Double.parseDouble(cg);
                if (d >= 0 && d <= 4) s.setCgpa(d);
                else System.out.println("Invalid CGPA, kept old one.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, kept old one.");
            }
        }
        manager.saveChanges();
        System.out.println("Student updated.");
    }

    static void deleteStudent() {
        System.out.print("Roll no of student to delete: ");
        String roll = sc.nextLine().trim();
        if (manager.deleteStudent(roll)) {
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // keeps asking until the user types a valid whole number in range
    static int readInt(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // fall through and ask again
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    static double readDouble(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                double d = Double.parseDouble(sc.nextLine().trim());
                if (d >= 0 && d <= 4) return d;
            } catch (NumberFormatException e) {
                // ask again
            }
            System.out.println("Please enter a value between 0.0 and 4.0.");
        }
    }
}
