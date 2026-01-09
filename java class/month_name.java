import java.util.Scanner;
public class month_name
{
     public  static  String  findIt(char ch)
     {
        if (ch=="jan" || ch=="feb" || ch =="march" || ch=="apr" || ch=="may" || ch=="june" || ch=="july" || ch=="august")
        
            return "month";
         
         
        else
        
               return "not a month" ;
        
     }
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        char ch;
        ch=sc.next().charAt(0);
        String output= month_name.findIt(ch);
        System.out.println("the given character "+ch+" is : "+output);
        sc.close();

        
     }
}

