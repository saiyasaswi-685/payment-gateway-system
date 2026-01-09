// // // public class  student {
// // //     String name;
// // //     String rollno;
// // //     char gender;

// // //     public static void main(String args[])
// // //     {
// // //         student e1 = new student();
// // //          e1.name ="saiyasaswi";
// // //          e1.rollno = "23P31A0504";
// // //          e1.gender = 'f';
// // //          System.out.println(e1.name+ " " + e1.rollno + "  " + e1.gender);

// // //     }
	//  }
// 	
    
// // // }

// // // public class hero
// // // {
// // //     String name;
// // //     int age;
// // //     boolean hero;
// // //     public static void main(String[] args) {
// // //         hero e1 = new hero();
// // //         e1.name = "PRABHAAS";
// // //         e1.age = 44;
// // //         e1.hero = true;
// // //         System.out.println(e1.name + " " + e1.age + " " + e1.hero);
// // //     }
// // // }

// // public class   friends {
// //    String name;
// //    int age;
// //    char grade;
// //    String rollno;
// //          friends e1 = new friends();
// //          e1.name = "sai yasaswi";
         

    
// // }


//       import java.util.Scanner;
// 	  class PerimeterofRect
// 	  {
// 	     public static void main(String args[])
// 		 {
// 		    Scanner sc=new Scanner(System.in);
// 			float l,b,p;
// 			l=sc.nextFloat();
// 			b=sc.nextFloat();
			
// 			p=2*(l+b);
			
// 			System.out.printf("Perimeter of the Rectangle is: %.2f",p);
// 			sc.close();
// 	  }

import java.util.Scanner;
public  class simpleI
{
    public static void main(String[] args) {
       float p,r,t,SI;
        Scanner sc = new Scanner (System.in);
        p = sc.nextFloat();
        t = sc.nextFloat();
        r = sc.nextFloat();
        SI = (p*t*r)/100;
        System.out.println("simple intrest is %.2f",SI);
        sc.close();

    }
}