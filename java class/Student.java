


// Define a class called "Student"
public class Student {

    // Attributes (data members)
    private String name;
    private int age;
    private String department;

    // Constructor
    public Student(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    // Methods
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    public void updateAge(int newAge) {
        age = newAge;
    }

    public String getName() {
        return name;
    }

    // Main method
    public static void main(String[] args) {
        // Create an object of the Student class
        Student student1 = new Student("John Doe", 20, "Computer Science");

        // Invoke methods
        student1.displayInfo();
        System.out.println();

        //Update age;
        student1.updateAge(21);
        student1.displayInfo();
        System.out.println();

        // Access name using getter method
        System.out.println("Student Name: " + student1.getName());
    }
}

