// Class with constructor overloading
class Person {
    String name;
    int age;

    // Constructor with no parameters
    public Person() {
        name = "Unknown";
        age = 0;
    }

    // Constructor with one parameter
    public Person(String name) {
        this.name = name;
        age = 0;
    }

    // Constructor with two parameters
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person information
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ConstructorOverloadingExample {
    public static void main(String[] args) {
        // Create objects using different constructors
        Person person1 = new Person();
        Person person2 = new Person("Alice");
        Person person3 = new Person("Bob", 25);

        // Display information
        person1.displayInfo();
        person2.displayInfo();
        person3.displayInfo();
    }
}
