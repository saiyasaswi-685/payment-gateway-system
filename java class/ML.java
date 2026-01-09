class  vehicle
{
void start()
{
    System.out.println("vehicle is starting");
}
void stop()
{
    System.out.println("vehicle is stoped");
}
void broken()
{
    System.out.println("vehicle is broken");
}

}

class car extends vehicle
{
void drive()
{
    System.out.println("car is driving");
}
void belts()
{
    System.out.println("car has breaks");
    
}
}

class ElectricCar extends car
{
    
void charge()
{
    System.out.println("electric car is chargeing");   
}
}
public class ML
{
    public static void main(String[] args) {
       ElectricCar sai=  new ElectricCar();
       sai.start();
       sai.drive();
       sai.charge();
       sai.stop();
       sai.belts();



        }
}

