import java.util.Scanner;
public class twodarray {
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter no of rows : ");
        int rows = sc.nextInt();
        System.out.println("enter no of clums : ");
        int cols = sc.nextInt();
        int [][] nums = new int [3][4];
        System.out.println("enter elements");
        for ( int i =0 ; i <  rows; i++)
        {
            for (int j =0 ; j < cols ; j++)
            {
                nums[i][j] = sc.nextInt();

            }
        }

        for ( int i =0 ; i <  rows; i++)
        {
            for (int j =0 ; j < cols ; j++)
            {
                System.out.println(nums[i][j] );

            }
        }

        
    }
    
}
