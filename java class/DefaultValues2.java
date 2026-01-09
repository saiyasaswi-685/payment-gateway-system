public class DefaultValues2
{ 
  byte b; 
  short s; 
  int x; 
  long l; 
  float f; 
  double d; 
  char ch; 
  boolean bool; 
   
  public static void main(String args[]) 
  { 
      DefaultValues2 obj=new DefaultValues2();    //Object Creation. 
    System.out.println("byte defult value ="+obj.b); 
   System.out.println("short default value ="+obj.s); 
   System.out.println("int default value = "+obj.x); 
   System.out.println("long default value = "+obj.l); 
   System.out.println("float default value = "+obj.f); 
   System.out.println("double default value=  "+obj.d); 
   System.out.println("character default value = "+obj.ch); 
   System.out.println("Boolean Default Value = "+obj.bool); 
   
  } 
}