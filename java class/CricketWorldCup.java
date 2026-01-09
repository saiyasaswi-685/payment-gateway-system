import java.util.Scanner;

public class CricketWorldCup {
    public static void main(String[] args) {
   
        int x;
        Scanner sc = new Scanner(System.in);

         
        x = sc.nextInt();

        if (x < 12) 
            System.out.println("No");
         else 
            System.out.println("Yes");
        

        sc.close(); // close the scanner to prevent resource leak
    }
}
