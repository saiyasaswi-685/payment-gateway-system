import java.util.Scanner;
class heron{
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        float  s,area;
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        s=(a+b+c)/2;
        area=(float)Math.sqrt(s*(s-a)(s-b)(s-c));
        System.out.printf("heron formula: %.2f",area);
        
    }    
}