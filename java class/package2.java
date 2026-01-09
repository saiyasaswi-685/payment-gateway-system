// MyClass.java (inside myPackage folder)
package myPackage;

public class MyClass {
    public void display() {
        System.out.println("Hello from MyClass in myPackage!");
    }
}
// Main.java
import myPackage.MyClass;  
// Importing the user-defined package

public class package2{
    public static void main(String[] args) {
        MyClass myObject = new MyClass(); // Creating an object of MyClass
        myObject.display(); // Calling the display method
    }
}