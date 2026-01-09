import java.util.Scanner;
public class FindElementCount {
    public static int ElementCount(int x[],int key)
    {
        int count = 0;
        for(int i=0;i<x.length;i++) {
            if(x[i]==key)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,x[],ele;
        n = sc.nextInt();
        x = new int[n];
        for(int i=0;i<n;i++) {
            x[i]=sc.nextInt();
        }
        ele = sc.nextInt();

        int res = FindElementCount.ElementCount(x,ele);
        System.out.println("The Element "+ele+" is found "+res+" times");
    }
}