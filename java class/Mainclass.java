class A 
{ 
    public void method1() 
    { 
         System.out.println("A's Method"); 
    } 
} 
class B extends A  
{ 
    public void method1() 
    { 
        System.out.println("B's Method"); 
    } 
} 
class C extends A 
{ 
    public void method1() 
    { 
        System.out.println("C's method"); 
    } 
} 
public class Mainclass 
{ 
     public static void main(String args[]) 
      { 
         A a; 
   a=new A(); 
   System.out.println("a holds the instance of class A"); 
   a.method1(); 
    
   a=new B(); 
   System.out.println("a holds the instance of class B"); 
   a.method1(); 
    
   a=new C(); 
   System.out.println("a holds the instance of class C"); 
   a.method1(); 
       } 
} 
