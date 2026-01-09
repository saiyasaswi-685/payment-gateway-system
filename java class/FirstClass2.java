=import java.util.Scanner;
import test.firstpack.FirstClass2;
public class Mainclass
{
public Static void main(String args[])
{
String name;
int age;
Scanner sc = new Scanner(System.in);
name = sc.nextLine();
age = sc.nextInt();
FirstClass2 f = new Firstclass2();
f.showInfo(name,age);
sc.close();
}
}