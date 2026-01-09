class Person  
{ 
    // Instance variables 
    String name; 
    int age; 
 
    // Constructor with parameters to initialize instance variables 
    public Person(String name, int age)  
    { 
        this.name = name; 
        this.age = age; 
    } 
 
    // Method to display person details 
    public void displayInfo()  
   { 
        System.out.println("Name: " + name); 
        System.out.println("Age: " + age); 
    } 
} 
 
// Main class 
public class Main3  
{ 
    public static void main(String[] args)  
    { 
        // Creating an object of Person class using the constructor 
        Person person1 = new Person("Ramesh", 25); 
 
        // Displaying person details 
        person1.displayInfo(); 
    } 
}