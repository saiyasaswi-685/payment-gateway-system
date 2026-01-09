public class Test {
    


public static void main(String[] args) 
{ 
try 
{ 
 int z = 10/0;
 System.out.println(z);
} 
catch(ArithmeticException e) 
{ 
System.out.println("Second parameter should be non zero"); 
} 
finally 
{ 
System.out.println("finally block executed"); 

} 
System.out.println("Task completed"); 
 } 
}
