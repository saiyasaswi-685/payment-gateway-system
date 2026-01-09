import java.util.Scanner;

 class codemind {
    public static void main(String args[])
    {
        int x,y;
        Scanner sc = new Scanner(System.in);
        
        x = sc.nextInt();
        y= sc.nextInt();
        System.out.printf("%d",x*y);
        sc.close();

    }
}
