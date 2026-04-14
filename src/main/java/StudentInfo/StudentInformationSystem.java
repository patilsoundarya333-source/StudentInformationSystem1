package StudentInfo;

import java.util.Scanner;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        boolean running = true;

        while(running) {
            System.out.println("\n===== STUDENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    if(ValidationUtils.isValidAge(age) &&
                       ValidationUtils.isValidGrade(grade)) {

                        Student s = new Student(name, age, grade, id, contact);
                        manager.addStudent(s);
                    }
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID or Name: ");
                    String search = sc.nextLine();

                    Student found = manager.searchStudent(search);

                    if(found != null) found.display();
                    else System.out.println("Not found!");
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    String uid = sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("New Age: ");
                    int uage = sc.nextInt();

                    System.out.print("New Grade: ");
                    double ugrade = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("New Contact: ");
                    String ucontact = sc.nextLine();

                    manager.updateStudent(uid, uname, uage, ugrade, ucontact);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    String did = sc.nextLine();

                    manager.deleteStudent(did);
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
