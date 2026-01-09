import java.util.Scanner;
public class electricity_bill{
    public static void total_bill(float u){
        float b;
        if(u<=50)
          b=(float) ((u*(0.50))+(0.50*20)/100);
        else if(u>50 && u<=150)
          b=(float) ((u*(0.75))+(0.75*20)/100);
        else if(u>150 && u<=250)
          b=(float) ((u*(1.20))+(1.20*20)/100);
        else 
          b=(float) ((u*(1.50))+(1.50*20)/100);

          System.out.println("The electricity bill is: "+b);
    }
    public static void main (String args[]){
        Scanner sc=new Scanner (System.in);
        float units;
        units=sc.nextFloat();
        electricity_bill.total_bill(units);
    } 
}
