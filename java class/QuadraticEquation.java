
import java.util.Scanner; 
public class QuadraticEquation  
{ 
    public static void main(String[] args)  
     { 
        Scanner sc = new Scanner(System.in); 
         
        // Input coefficients a, b, and c 
        System.out.println("Enter the value of a: "); 
        double a = sc.nextDouble(); 
         
        System.out.println("Enter the value of b: "); 
        double b = sc.nextDouble(); 
         
        System.out.println("Enter the value of c: "); 
        double c = sc.nextDouble(); 
         
        // Calculate the discriminant 
        double discriminant = b * b - 4 * a * c; 
         
        // Check if roots are real or complex 
        if (discriminant > 0)  
       { 
            // Two distinct real roots 
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a); 
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a); 
             
            System.out.println("Root 1 = " + root1); 
            System.out.println("Root 2 = " + root2); 
        }  
       else if (discriminant == 0)  
       { 
            // Two equal real roots 
            double root = -b / (2 * a); 
            System.out.println("Both roots are equal: Root = " + root); 
        }  
        else  
        { 
            // Complex roots 
            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a); 
             
            System.out.println("Root 1 = " + realPart + " + " + imaginaryPart + "i"); 
            System.out.println("Root 2 = " + realPart + " - " + imaginaryPart + "i"); 
        } 
    
        sc.close(); 
    } 
} 