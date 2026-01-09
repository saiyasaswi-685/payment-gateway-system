import java.util.Scanner;

public class biggestNumber {
    public static int findbigger(int x, int y)
    {
        if(x>=y)
        return x;
        else
        return y;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m,n;
        m= sc.nextInt();
        n= sc.nextInt();
        int larger = biggestNumber.findbigger(m,n);
        System.out.println("The biggest number among "+m+" and "+n+" is: "+larger);

    }
}
