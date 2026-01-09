import java.util.Scanner;
public class colors{
    public static void color (char ch){
        if(ch=='V')
          System.out.println("VIOLET");
        else if(ch=='I')
          System.out.println("INDIGO");
        else if(ch=='B')
          System.out.println("BLUE");
        else if(ch=='G')
          System.out.println("GREEN");  
        else if(ch=='Y')
          System.out.println("YELLOW");
        else if(ch=='O')
          System.out.println("ORANGE");
        else if(ch=='R')
          System.out.println("RED");
        else 
          System.out.println("Invalid input");          

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        char ch;
        ch=sc.next().charAt(0);
        colors.color(ch);
    }
}