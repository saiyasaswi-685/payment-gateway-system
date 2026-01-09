// import java.util.Scanner;

// public class apna_College {
//     public static void main(String[] args) {
//         int n,sum;
//         Scanner sc = new Scanner(System.in);
//         n= sc.nextInt();
//         sum= n*(n+1)/2;
//         System.out.println(sum);

//     }
// }
import java.util.Scanner;
public class apna{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1 ; i<=n;i++)
        {
           int k= i*5;
            System.out.println(k + " " + "table");
        }
        
    }
}