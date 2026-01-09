// //import java.util.scanner;
// class perimeterofrect
//    {
//      pubilc static void main(String args[])
//        {
//            Scanner sc = new Sanner(System.in);
//                float  l,b,p;
//                 l= sc.nextFloat();
//                 b= sc.nextFloat();
//                p=2*(l+b);
//                  System.out.printf("perimeter of a rectangle is %.2f",p);
//                 sc.close();
// }
//     }//
 


 

// import java.util.scanner;
// class simpleinterst
 
//     {
//         pubilc static void main(String args[])
//            {
//               Scanner sc= new scanner(System.in);
//                 float p,t,r,SI;
//               p=sc.nextFloat();
//               t=sc.nextFloat();
//               r=sc.nextFloat();
//               SI=(p*t*r*)/100;          
//              System.out.printf("simple interst is %.2f",SI);
//              sc.close();
//            }
//    }



//for
import java.util.Scanner;
public class sum{
    public static void num(int n){
        int sum=0;
        for(int i=0;i<=n;i++){
            sum=(int)(sum+Math.pow(i,2));
        }    
            System.out.println(sum);
        
    }
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        int n;
        n=sc.nextInt();
        sum.num(n);
    }
}








