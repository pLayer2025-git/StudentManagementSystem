import java.util.*;

// Student class
class Student {
    private int id;
    private String name;
    private int age;
    private double grade;

    public Student(int id, String name, int age, double grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student s = (Student) obj;
        return id == s.id; // unique ID defines equality
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-5d %-6.2f", id, name, age, grade);
    }
}

// Comparator for sorting by name
class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}

// Comparator for sorting by grade descending
class GradeComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGrade(), s1.getGrade());
    }
}

// Main Student Management System
public class StudentManagementSystem {
    public static void main(String[] args) {
        // 1. Store students in ArrayList
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Mohan", 18, 88.5));
        students.add(new Student(102, "Anita", 17, 92.0));
        students.add(new Student(103, "Ravi", 19, 75.5));
        students.add(new Student(104, "Mohan", 18, 88.5)); // duplicate

        // 2. Remove duplicates using Set
        Set<Student> uniqueStudents = new HashSet<>(students);
        students = new ArrayList<>(uniqueStudents);

        // 3. Fast lookup using HashMap
        Map<Integer, Student> studentMap = new HashMap<>();
        for (Student s : students) {
            studentMap.put(s.getId(), s);
        }

        // 4. Sort by name
        students.sort(new NameComparator());

        // 5. Print formatted report
        System.out.println("Student Report (Sorted by Name):");
        System.out.printf("%-5s %-15s %-5s %-6s%n", "ID", "Name", "Age", "Grade");
        System.out.println("------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }

        // 6. Sort by grade descending
        students.sort(new GradeComparator());
        System.out.println("\nStudent Report (Sorted by Grade Desc):");
        System.out.printf("%-5s %-15s %-5s %-6s%n", "ID", "Name", "Age", "Grade");
        System.out.println("------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }

        // 7. Lookup a student by ID
        int lookupId = 102;
        System.out.println("\nLookup Student with ID " + lookupId + ":");
        Student found = studentMap.get(lookupId);
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Student not found.");
        }
    }
}
