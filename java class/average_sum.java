import java.util.Scanner;

public class average_sum {
  public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter any five numbers");
    int a= sc.nextInt();
    int b = sc.nextInt();
    int c= sc.nextInt();
    int d = sc.nextInt();
    int e = sc.nextInt();
    float avg = (float)(a+b+c+d+e)/5;
    System.out.println(avg);
    sc.close();



    


  }   
}
