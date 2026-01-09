import java.util.Scanner;

public class simpleCalculator {
    public static int calculate()
    {
    Scanner sc = new Scanner(System.in);
    int opt,value1=0,value2=0,res=Integer.MIN_VALUE;
    System.out.println("1.ADD\n2.SUB\n3.DIV\n.4mul");
    System.out.println("ENTER YOUR CHOICE");
    opt=sc.nextInt();
    if(opt>=1 && opt<=4)
    {
        System.out.println("enter any two numbers");
        value1 =sc.nextInt();
        value2 =sc.nextInt();



    }
    switch(opt)
    {
    case 1:
                   res=value1+value2;
                   break;
    case 2:
                   res=value1-value2;
                   break;
    case 3:
                   res=value1/value2;
                   break;
    case 4:
                   res=value1*value2;
                   break;
    default: 
               System.out.println("Invalid Input, please choose from 1 to 4");
    }
    return res;
    }

public static void main(String[] args) {
     int  result =simpleCalculator.calculate();
     if(result!=Integer.MIN_VALUE)
     System.out.println(result);
}

    


}
