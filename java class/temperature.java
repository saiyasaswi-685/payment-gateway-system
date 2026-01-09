import java.util.Scanner;
public class temperature{
    public static void weather(float t){
       if(t<0)
       System.out.println("Freezing weather");
       else if(t>=0 && t<10)
        System.out.println("Very cold weather");
       else if(t>=10 && t<20)
        System.out.println("Cold weather");
       else if(t>=20 && t<30)
        System.out.println("Normal weather");
       else if(t>=30 && t<40)
        System.out.println("Hot");
       else {
        System.out.println("Very hot");
       }  
    }
    public static void main (String args[]){
        Scanner sc=new Scanner (System.in);
           float t;
           t=sc.nextFloat();
           temperature.weather(t);
    }
}