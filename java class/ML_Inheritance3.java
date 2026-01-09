class Vehicle 
{ 
    public void start() 
    { 
       System.out.println("Vehicle is Started"); 
    } 
    public void stop() 
    { 
        System.out.println("Vehicle is Stopeed"); 
    } 
} 
class Car extends Vehicle 
{ 
    public void refuel() 
    { 
        System.out.println("Car is refueling with Petrol"); 
    } 
} 
class ElectricalCar extends Car 
{ 
    public void charge() 
    { 
        System.out.println("Vehicle run with Charging"); 
    } 
} 
public class ML_Inheritance3 { 
    public static void main(String[] args) { 
        Car Waginor =new Car(); 
        Waginor.start(); 
        Waginor.refuel(); 
        Waginor.stop(); 
        ElectricalCar tesla =new ElectricalCar(); 
        tesla.start(); 
        tesla.charge(); 
        tesla.stop(); 
    } 
} 