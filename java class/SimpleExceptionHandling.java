
public class SimpleExceptionHandling  
{ 
    public static void main(String[] args)  
    { 
        int num1 = 10; 
        int num2 = 0; 
 
        try { 
              // Trying to divide by zero, which will cause an exception 
              int result = num1 / num2; 
              System.out.println("Result: " + result); 
         }  
         catch (ArithmeticException e)  
{ 
              // Handling the division by zero error 
              System.out.println("Error: Cannot divide by zero."); 
         }  
         finally  
{ 
              // This block will always execute 
              System.out.println("End of try-catch block."); 
         } 
       } 
} 
 