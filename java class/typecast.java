public class typecast {
    public static void main(String[] args) {
        //Implicit  
        int x=15;
         float y;
         y=x;          //Assignment
        System.out.println(x);
        System.out.println(y);
        //Explicit  Casting Demo
        double pi=3.14256;
        float pi_copy;
        pi_copy=(float)pi;
        System.out.println(pi);
        System.out.println(pi_copy);
    }
}