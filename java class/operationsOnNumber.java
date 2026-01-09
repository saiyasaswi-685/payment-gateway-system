// // import java.util.Scanner;

// // public class operationsOnNumber {
// //     public static int findgigit(int n)
// //     {
// //         int digit_count=(int)Math.log10(n)+1;
// //         return digit_count;
// //     }
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         int n;
// //          n=sc.nextInt();
// //          System.out.println("number count ="+operationsOnNumber.findgigit(n));
// //     }
// // }
// // import java.util.Scanner;
 
// // public class operationsOnNumber {
// //     public static int findgigit(int n)
// //     {   int sum=0;
// //         while(n>9)
// //         {
// //        int  r=n%10;
// //        sum=sum+r;
// //          n=n/10;
// //         }
// //         return sum+n;
// //     }
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         int n;
// //          n=sc.nextInt();
        
// //          System.out.println("adding the digits ="+operationsOnNumber.findgigit(n));
// //     }
// // }
// import java.util.Scanner;
 
// public class operationsOnNumber {
//     public static int findgigit(int n)
//     {   int mul=1;
//         while(n>9)
//         {
//        int  r=n%10;
//        mul=mul*r;
//          n=n/10;
//         }
//         return mul*n;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n;
//          n=sc.nextInt();
        
//          System.out.println("multipication the digits ="+operationsOnNumber.findgigit(n));
//     }
// }

// import java.util.Scanner;
 
// public class operationsOnNumber {
//     public static int findgigit(int n)
//     {   int sum=0,mul=1;
//         while(n!=0)
//         {
//        int  r=n%10;
//        sum=sum+r;
//        mul = mul*r;
//          n=n/10;
//         }
        
//         return mul-sum;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n;
//          n=sc.nextInt();
        
//          System.out.println("diff of the digits ="+operationsOnNumber.findgigit(n));
//     }
// }
import java.util.Scanner;
 
public class operationsOnNumber {
    public static int findgigit(int n)
    {  
        while(n!=0)
        {
       int  r=n%10;
      
         n=n/10;
        }
        
        return 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
         n=sc.nextInt();
        
         System.out.println("diff of the digits ="+operationsOnNumber.findgigit(n));
    }
}