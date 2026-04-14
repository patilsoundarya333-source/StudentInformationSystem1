package StudentInfo;

public class Student {
	
	    private String name;
	    private int age;
	    private double grade;
	    private String studentId;
	    private String contact;

	    public Student(String name, int age, double grade, String studentId, String contact) {
	        this.name = name;
	        this.age = age;
	        this.grade = grade;
	        this.studentId = studentId;
	        this.contact = contact;
	    }

	    // Getters
	    public String getName() { return name; }
	    public int getAge() { return age; }
	    public double getGrade() { return grade; }
	    public String getStudentId() { return studentId; }
	    public String getContact() { return contact; }

	    // Setters
	    public void setName(String name) { this.name = name; }

	    public void setAge(int age) {
	        if(age > 0) this.age = age;
	        else System.out.println("Invalid age!");
	    }

	    public void setGrade(double grade) {
	        if(grade >= 0 && grade <= 100) this.grade = grade;
	        else System.out.println("Invalid grade!");
	    }

	    public void setContact(String contact) { this.contact = contact; }

	    // Display
	    public void display() {
	        System.out.println("ID: " + studentId);
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Grade: " + grade);
	        System.out.println("Contact: " + contact);
	        System.out.println("---------------------------");
	    }
}


