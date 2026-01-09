// // import java.util.Scanner;
// // public class basic {
// //     public static void main(String args[])
// //     {
// //         float a,b;
// //         Scanner sc = new Scanner(System.in);
// //         System.out.println("enter any two numbers");
// //         a = sc.nextInt();
// //         b = sc.nextInt();
// //         float add = a+b;
// //         float sub = a-b;
// //         float mul = a*b;
// //          float div = a/b;
         
// //          System.out.println("sum =  "+add);
// //          System. out.println("mul=  "+mul);
// //          System.out.println("sub=  "+sub);
        
// //          System.out.printf("value up to  two decimal numbers %.2f%n",div);
// //          sc.close();


// //     }

     
// // }
//  import java.util.Scanner;
//  public class perimetr
//  {
//     public static void main(String args[])
//      {
//         int a,b;
//          Scanner sc = new Scanner (System.in);
//          System.out.println("enter any 2 numbers ");
//          a = sc.nextInt();
//          b = sc.nextInt();
//          int rectangle = 2*(a+b);
//          System.err.printf("perimetr of a reactangle is %.2f",rectangle);
//          sc.close();



//      }

//  }



      import java.util.Scanner;
	  class PerimeterofRect
	  {
	     public static void main(String args[])
		 {
		    Scanner sc=new Scanner(System.in);
			float l,b,p;
			l=sc.nextFloat();
			b=sc.nextFloat();
			
			p=2*(l+b);
			
			System.out.printf("Perimeter of the Rectangle is: %.2f",p);
			sc.close();
		 }
	  }
