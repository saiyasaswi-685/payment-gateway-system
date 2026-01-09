// // import java.util.Scanner;
// // public class FourMultiples {
// //  public static void print(int n)
// //  {
// //     for(int i=4;i<=n;i=i + 4)
// //     {
// //         System.out.print(i+" ");
// //     }
// //  }
// // public static void main(String[] args) {
// //     Scanner sc = new Scanner(System.in);
// //     int n;
// //     n=sc.nextInt();
// //     FourMultiples.print(n);
// //     sc.close();

// // }
// // }

// // import java.util.Scanner;
// // public class FourMultiples {
// //  public static void print(int n)
// //  {
// //     for(int i=1;i<=n;i ++)
// //     {
       
// //         System.out.println("4 x "+i+" = "+(4*i)); // 4  x 1 = 4
// //     }
// //  }
// // public static void main(String[] args) {
// //     Scanner sc = new Scanner(System.in);
// //     int n;
// //     n=sc.nextInt();
// //     FourMultiples.print(n);
// //     sc.close();

// // }
// // }
// // import java.util.Scanner;
// // public class FourMultiples {
// //  public static void print(int n, int m)
// //  {
// //     for(int i=1;i<=m;i ++)
// //     {
       
// //         System.out.println(n+" x "+i+" = "+(n*i)); // 4  x 1 = 4
// //     }
// //  }
// // public static void main(String[] args) {
// //     Scanner sc = new Scanner(System.in);
// //     int n,m;
// //     n=sc.nextInt();
// //     m=sc.nextInt();
// //     FourMultiples.print(n,m);
// //     sc.close();

// // }
// // }


// // 1 + x + x^2 + x^3 + x^4 +........+ x^n

// // import java.util.Scanner;
// // public class Expression1
// // {
// //    public static int calculate(int x,int n)
// //    {
// //       int sum=1;
// //       for(int i=1;i<=n;i++)
// // 	  {
// // 	     sum=sum+(int)Math.pow(x,i);
// // 	  }
// // 	  return sum;
// //    }
// //    public static void main(String args[])
// //    {
// //       Scanner sc=new Scanner(System.in);
// // 	  int x,n;
// // 	  x=sc.nextInt();
// // 	  n=sc.nextInt();
// // 	  int result=Expression1.calculate(x,n);
// // 	  System.out.println(result);
// //    }
// // }

// // 1 - x + x^2 - x^3 + x^4 -........+(-1)^n*x^n

// import java.util.Scanner;
// public class expression{
//     public static void calculate(int x,int n){
//         int sum=1;
//         for(int i=1;i<=n;i++){
//             if(i%2==0)
//                 sum=sum+(int) Math.pow(x,i); //  sum= sum+(int)math.pow(x,i);
//             else 
//                sum=sum-(int)Math.pow(x,i);
//         }
//         System.out.println(sum);
//     }
//     public static void main (String args[]){
//     Scanner sc=new Scanner(System.in);
//     int x,n;
//     x=sc.nextInt();
//     n=sc.nextInt();
//     expression.calculate(x,n);
// }
// }

// 1+ 1/x + 1/x^2 + 1/x^3 +......+ 1/x^n

// import java.util.Scanner;
// public class expression{
//     public static void calculate(int x,int n){
//         float sum=1;
//         for(int i=1;i<=n;i++){
//             if(i%2==0)
//                 sum=sum+1/(float)Math.pow(x,i);
//             else 
//                sum=sum-1/(float)Math.pow(x,i);
//         }
//         System.out.println(sum);
//     }
//     public static void main (String args[]){
//     Scanner sc=new Scanner(System.in);
//     int x,n;
//     x=sc.nextInt();
//     n=sc.nextInt();
//     expression.calculate(x,n);
// }
// }

import java.util.Scanner;
public class expression2
{
     public static  void num (int x,int n)
     {
           int sum=1;
           for(int i=1;i<n;i++)
           {
             if(i%2==0)
             sum= sum+(int)Math.pow(x,i);
             else
             sum= sum-(int)Math.pow(x,i);

           }
           System.out.println(sum);
     }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x,n;
        
     }
    
}
