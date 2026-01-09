// Program to input basic salary of an employee and calculate its gross salary according to following.
// Basic Salary <=10000 	==> HRA=20%, DA=80%
// Basic Salary <=20000    ==> HRA=25%, DA=90%
// Basic Salary >20000     ==> HRA=30%, DA=95%

import java.util.Scanner;
public class grossSalary {
     public static void findit(int bs)
     {
        if(bs<=10000)
        System.out.println("HRA=20%, DA=80%");
        else if (bs<=20000 )
        System.out.println(" HRA=25%, DA=90%\r\n");
        else
        System.out.println("HRA=30%, DA=95% ");
                        
     }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bs;
        bs = sc.nextInt();
        grossSalary.findit(bs);
        sc.close();

     }
}
