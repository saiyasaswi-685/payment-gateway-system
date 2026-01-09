import java.util.Scanner;

public class arrays2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int marks[] = new int[size];

        // Input
        for (int i = 0; i < size; i++) {
            marks[i] = sc.nextInt();
        }
        int x = sc.nextInt();

        // Output
        System.out.println("You entered:");
        for (int i = 0; i < marks.length; i++) {
            if( marks[i]==x)
            {
            System.out.println("index found at "+i);
            }
        }

        sc.close();
    }
}
