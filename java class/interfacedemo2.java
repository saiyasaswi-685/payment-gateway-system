interface Animal
{
    void sound();
    void eat();
}
class Dog implements Animal
{
    public void sound()
    {
        System.out.println("Dog makes sound like bow bow....");
    }
    public void eat()
    {
        System.out.println("Dog can eat meat");
    }
    public void guard()
    {
        System.out.println("Dogs will protect your home");
    }
}
class Cow implements Animal
{
    public void sound()
    {
        System.out.println("cow makes sound like ambaa...");
    }
    public void eat()
    {
        System.out.println("cow will eat grass");
    }
}
class Tiger implements Animal
{
     public void sound()
     {
        System.out.println("Tiger makes roaring");
     }
     public void eat()
     {
        System.out.println("Tiger can eat meat");
     }
     public void attack()
     {
        System.out.println("Tiger attacks the human beings and animals");
     }
}
public class InterfaceAnimal {
    public static void main(String[] args) {
        Animal a;
        a = new Dog();
        System.out.println("Currently parent reference varaible a stores Dog instances");
        a.sound();
        a.eat();

        a = new Cow();
        System.out.println("Currently parent reference varaible a stores cow instances");
        a.sound();
        a.eat();

        a = new Tiger();
        System.out.println("Currently parent reference varaible a stores Tiger instances");
        a.sound();
        a.eat();
    }
    
}