class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
    void guard(){
        System.out.println("Dog will guard the house");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("Cat is meowing");
    }
}
class Snake extends Animal{
    void slither (){
       System.out.println("snake is slithering");
    }
}
class cow extends Animal
{
    void   amba()
    {
        System.out.println("cow sounds like ambha....");
    }
}
public class H_Inheritance{
    public static void main(String[] args) {
        Cat cat=new Cat();
        cat.eat();
        cat.meow();
        cat.sleep();

        Dog dog=new Dog();
        dog.eat();
        dog.bark();
        dog.guard();
        
        Snake snake=new Snake();
        snake.eat();
        snake.slither();

        cow Cow =new cow();
        Cow.eat();
        Cow.amba();
        Cow.sleep();


    }
}