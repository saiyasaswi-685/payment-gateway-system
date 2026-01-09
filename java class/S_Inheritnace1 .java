class Animal  
{ 
    public void eat() 
 { 
    System.out.println("Animal is eating"); 
 } 
} 
 
class Dog extends Animal  
{ 
     void bark()  
{ 
          System.out.println("Dog is barking"); 
     } 
 void guard() 
 { 
    System.out.println("Dog is protecting your home"); 
 } 
} 
 
public class S_Inheritnace1  
{ 
    public static void main(String[] args)  
     { 
         Dog dog = new Dog(); 
         dog.eat();     // Output: Animal is eating 
         dog.bark();    // Output: Dog is barking 
 dog.guard();   // Output: Dog is protecting your home 
    } 
} 