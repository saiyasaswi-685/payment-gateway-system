// import java.util.Scanner;

// public class calculateSum1 {
//      public static int  calculateSum(int arr[]){
//         int sum =0;
//         for(int i=0;i<arr.length;i++)
//         {
//             sum=sum+arr[i];

//         }
//         return sum;
//      }
//      public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n,x[];
//         n= sc.nextInt();
//         x=new int [n];
//         for(int i=0;i<n;i++)
    
//         x[i]=sc.nextInt();
//         int sum_value = calculateSum1.calculateSum(x);
//         System.out.println("Sum of elements = "+sum_value);
//      }
// }











import java.util.Scanner;
public class ArrayDemo3 {
    public static int FindSum(int x[])
    {
        int sum=0;
        for(int i=0;i<x.length;i++) {
            sum = sum+x[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int n,x[];
        Scanner sc= new Scanner(System.in);
        n = sc.nextInt();
        x = new int[n];
        for(int i=0;i<n;i++) {
            x[i] = sc.nextInt();
        }
        int sum = ArrayDemo3.FindSum(x);
        System.out.println(sum);

        //int product = Array

        sc.close();
    }
}