import java.io.*;
import java.util.*;

// ONE-FILE VERSION: use this for online compilers (all 3 classes are in this file).
// The records are saved in students.csv in the same folder.
// Student Record System - HITMS University, Software Engineering, Section Alpha

/**
 * Student Record System
 * HITMS University, Hyderabad - Software Engineering, Section Alpha
 * Run this file to start the program.
 */
public class Main {
    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager("students.csv");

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

/**
 * Student.java
 * Holds the data of one student.
 */
class Student {
    private String rollNo;
    private String name;
    private String section;
    private int semester;
    private double cgpa;

    public Student(String rollNo, String name, String section, int semester, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.section = section;
        this.semester = semester;
        this.cgpa = cgpa;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getSection() { return section; }
    public int getSemester() { return semester; }
    public double getCgpa() { return cgpa; }

    public void setName(String name) { this.name = name; }
    public void setSection(String section) { this.section = section; }
    public void setSemester(int semester) { this.semester = semester; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    // one line of the csv file
    public String toCsv() {
        return rollNo + "," + name + "," + section + "," + semester + "," + cgpa;
    }

    // make a student back from a csv line
    public static Student fromCsv(String line) {
        String[] p = line.split(",");
        return new Student(p[0].trim(), p[1].trim(), p[2].trim(),
                Integer.parseInt(p[3].trim()), Double.parseDouble(p[4].trim()));
    }

    @Override
    public String toString() {
        return String.format("%-6s %-12s %-8s %-9d %.2f", rollNo, name, section, semester, cgpa);
    }
}

/**
 * StudentManager.java
 * Does all the work: add, search, update, delete, save and load.
 */
class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private final String fileName;

    public StudentManager(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    public boolean addStudent(Student s) {
        if (findByRoll(s.getRollNo()) != null) {
            return false; // roll no already used
        }
        students.add(s);
        saveToFile();
        return true;
    }

    public Student findByRoll(String rollNo) {
        for (Student s : students) {
            if (s.getRollNo().equals(rollNo)) {
                return s;
            }
        }
        return null;
    }

    public ArrayList<Student> searchByName(String text) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean deleteStudent(String rollNo) {
        Student s = findByRoll(rollNo);
        if (s == null) {
            return false;
        }
        students.remove(s);
        saveToFile();
        return true;
    }

    public ArrayList<Student> getAllSorted() {
        ArrayList<Student> copy = new ArrayList<>(students);
        copy.sort(Comparator.comparing(Student::getRollNo));
        return copy;
    }

    // call this after changing a student's details
    public void saveChanges() {
        saveToFile();
    }

    private void saveToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                out.println(s.toCsv());
            }
        } catch (IOException e) {
            System.out.println("Could not save file: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(fileName);
        if (!f.exists()) {
            return; // first run, nothing to load
        }
        try (BufferedReader in = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCsv(line));
                }
            }
        } catch (Exception e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}
