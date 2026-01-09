import java.util.Scanner;
 class codechef
 {
     public static void main(String args[])
     {
         
         Scanner sc = new Scanner (System.in);
         int x,y,N,k;
         N=sc.nextInt();
         while(N<=4)
          x=sc.nextInt();
           y =sc.nextInt();
            
           k=  x-y;
         System.out.printf("%d",k);
         sc.close();
     }
 }