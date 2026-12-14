import java.io.*;
import java.util.*;

/**
 * StudentManager.java
 * Does all the work: add, search, update, delete, save and load.
 */
public class StudentManager {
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
