class A{
    public  void display()
    {
        System.out.println("hii");
    }
}
class B extends A{
    @Override
    public void display()
    {
     System.out.println("hello");
    }
}
public class final_override
{
    public static void main(String args[])
    {
    
        B obj = new B();
        obj.display();
    }
}