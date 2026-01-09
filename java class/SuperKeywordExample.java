// Parent class
class Animal {
    String name = "Animal";

    void sound() {
        System.out.println("Animal sound");
    }
}

// Child class
class Dog extends Animal {
    String name = "Dog";

    void display() {
        System.out.println("Child name: " + name);
        System.out.println("Parent name: " + super.name);
    }

    @Override
    void sound() {
        super.sound();  // Calls the sound method of Animal class
        System.out.println("Dog barks");
    }
}

public class SuperKeywordExample {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.display();
        dog.sound();
    }
}
