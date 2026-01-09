import java.util.Scanner;
public class triangles
{
  public static void findit(int a, int b, int c)
  {
    if(a + b > c && a + c > b && b + c > a )

    System.out.println("Traingle is  valid");
    else
     System.out.println("Traingle is in valid");
  }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System . in);
        int a,b,c;
        a= sc.nextInt();
        b= sc.nextInt();
        c= sc.nextInt();
        triangles.findit(a,b,c);
    }
}
