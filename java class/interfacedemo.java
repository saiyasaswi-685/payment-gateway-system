interface interfacedemo1
{
    public void method1();
    public void method2();

}
//abstract class implements interfacedemo1
class test implements interfacedemo1
{
    public void method1()
    {
        System.out.println("This method 1 defination");

    }
    public void method2()
    {
        System.out.println("this method 2 defination");
    }

}
class mainclass
{
    public static void main(String args[])
    {
        interfacedemo1 i = new test();
        i.method1();
        i.method2();
    }
}