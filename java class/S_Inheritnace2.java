class Animal {
    void eat()
    {
        System.out.println("animal is eating");    
    }
    void sleep()
    {
        System.out.println("animal is sleeping");    
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
    void protect()
    {
        System.out.println("Dog is protected");
    }
}

public class S_Inheritnace2 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();  	// Output: Animal is eating
        dog.bark(); 	// Output: Dog is barking
    }
}
