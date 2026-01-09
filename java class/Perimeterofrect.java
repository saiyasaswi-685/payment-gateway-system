 import java.util.Scanner;
  public class Perimeterofrect
    {
        public static void main(String args[])
          {
                  Scanner sc= new Scanner(System.in);
                  int l, b,p;
                    l=sc.nextInt();
                    b=sc.nextInt();
                   float p =(float) 2*(l+b);
              System.out.printf("perimeter %.2f",p);
               sc.close();
}
}