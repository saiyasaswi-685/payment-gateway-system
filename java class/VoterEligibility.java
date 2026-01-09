import java.util.Scanner;

public class VoterEligibility 
{
    public static boolean FindEligibility(int x)
    {
        if(x>=18) {
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        int x;
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();
        
        boolean status = VoterEligibility.FindEligibility(x);
        
        if(status)
        {
            System.out.println("Eligible for voting");
        }
        else
        {
            System.out.println("Not Eligible for voting");
        }
        sc.close();
    }
}