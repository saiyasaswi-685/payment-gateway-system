
import java.util.Scanner;

class Distance
 {

    public static void main(String args[])
 {
        Scanner sc = new Scanner(System.in);
        int x1, y1, x2, y2;
        float dist;
        System.out.println("enter 4  numbers");
        x1 = sc.nextInt();
        y1 = sc.nextInt();
        x2 = sc.nextInt();
        y2 = sc.nextInt();
        dist = (float)Math.sqrt(((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1)));
        System.out.printf("distance is %.2f", dist);
        sc.close();

    }
}
