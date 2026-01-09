import java.util.Scanner;
class pythogoorus {
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        int s1,s2;
        float hyp;
        s1=sc.nextInt();
        s2=sc.nextInt();
        hyp=(float)Math.sqrt((s1*s1)+(s2*s2));
        System.out.printf("hypotenuse= %.2f",hyp);
        
    }

}