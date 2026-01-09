public class Calculator2 {
    

 
 
 
     // Method to add two integers 
     public int add(int a, int b)  
{ 
          return a + b; 
     } 
 
     // Overloaded method to add three integers 
     public int add(int a, int b, int c)  
{ 
          return a + b + c; 
     } 
 
     // Overloaded method to add two double values 
     public double add(double a, double b)  
{ 
          return a + b; 
     } 
 
     // Overloaded method to add an integer and a double 
     public double add(int a, double b)  
{ 
          return a + b; 
     } 
 
     // Overloaded method to add a double and an integer 
     public double add(double a, int b)  
{ 
          return a + b; 
     } 

} 


 
          
public class MethodOverloadingExample  
{ 
    public static void main(String[] args)  
     { 
 // Object Creation 
         Calculator2 calc = new Calculator2(); 
 
         // Calling different overloaded methods 
         System.out.println("Addition of two integers (5 + 10): " + calc.add(5, 10)); 
         System.out.println("Addition of three integers (1 + 2 + 3): " + calc.add(1, 2, 3)); 
         System.out.println("Addition of two doubles (5.5 + 2.5): " + calc.add(5.5, 2.5)); 
         System.out.println("Addition of an integer and a double (5 + 2.5): " + calc.add(5, 2.5)); 
         System.out.println("Addition of a double and an integer (5.5 + 3): " + calc.add(5.5, 3)); 
      } 
} 
 