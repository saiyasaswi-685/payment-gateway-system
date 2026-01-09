
// Abstract class
abstract class Shape {
    // Abstract method (no implementation)
    abstract double area();

    // Concrete method
    public void display() {
        System.out.println("This is a shape.");
    }
}

// Subclass 1: Circle
class Circle extends Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implementing the abstract method
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Subclass 2: Rectangle
class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implementing the abstract method
    @Override
    double area() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape myCircle = new Circle(5.0);    // Create a Circle object
        Shape myRectangle = new Rectangle(4.0, 6.0);  // Create a Rectangle object

        // Display areas of the shapes
        System.out.println("Circle area: " + myCircle.area());         // Output: Circle area: 78.53981633974483
        System.out.println("Rectangle area: " + myRectangle.area());   // Output: Rectangle area: 24.0
    }
}