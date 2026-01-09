class Vehicle {
         void drive()
         {
    System.out.println("Car is driving");  
         } 
         void brekdown()
         {
            System.out.println("vehicle is breakdown");   
         }
}

class Car extends Vehicle {
    void start()
    {
        System.out.println("Vehicle is starting");
    }
}

public class S_Inheritnace3 {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();  // Output: Vehicle is starting
        car.drive();  // Output: Car is driving
    }
}
