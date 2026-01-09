import java.util.Scanner;
import test.firstpack.FirstClass;
public class Mainclass
{
public Static void main(String args[])
{
String name;
int age;
Scanner sc = new Scanner(System.in);
name = sc.nextLine();
age = sc.nextInt();
FirstClass f = new Firstclass();
f.showInfo(name,age);
sc.close()
}
}