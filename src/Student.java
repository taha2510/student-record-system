/**
 * Student.java
 * Holds the data of one student.
 */
public class Student {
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
