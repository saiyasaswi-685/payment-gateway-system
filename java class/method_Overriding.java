class animal
{
    public void eat()
    {
        System.out.println("animal is eating");
    }
    public void sound()
    {
        System.out.println("animal is makes sound");
    }
}
class dog extends animal
{
    public void guard()
    {
        System.out.println("dog is protecting therir house ");
    }
    @Override
    public void sound()
    {
        System.out.println("dog makes sound like bow bow....");
    }
}
public class method_Overriding {
    public static void main(String args[])
    {
    dog obj1 = new dog(); // default constauctor
    obj1.eat();   // parent method
    obj1.sound();  // child method
    obj1.guard();  // child method
    }

    
}
