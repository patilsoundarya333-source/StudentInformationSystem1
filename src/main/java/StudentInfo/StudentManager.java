package StudentInfo;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    // View All
    public void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for(Student s : students) {
            s.display();
        }
    }

    // Search
    public Student searchStudent(String input) {
        for(Student s : students) {
            if(s.getStudentId().equalsIgnoreCase(input) ||
               s.getName().equalsIgnoreCase(input)) {
                return s;
            }
        }
        return null;
    }

    // Update
    public void updateStudent(String id, String name, int age, double grade, String contact) {
        Student s = searchStudent(id);

        if(s != null) {
            if(ValidationUtils.isNotEmpty(name)) s.setName(name);
            if(ValidationUtils.isValidAge(age)) s.setAge(age);
            if(ValidationUtils.isValidGrade(grade)) s.setGrade(grade);
            if(ValidationUtils.isNotEmpty(contact)) s.setContact(contact);

            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Delete
    public void deleteStudent(String id) {
        boolean removed = students.removeIf(s -> s.getStudentId().equalsIgnoreCase(id));

        if(removed) System.out.println("Student deleted!");
        else System.out.println("Student not found!");
    }
}