public class ptiondemo10 {
    


    public static int division(int a,int b)throws Arithmeticption{
        if(b==0)
            throw new Arithmeticption("Don't divide a number with zero");
        return a/b;
    }
    public static void main(String[] args) {
        try{
        int result = division(15,0);
        System.out.println(result);
        }
        catch(Arithmeticption ae){
            System.out.println(ae);
        }
    }
}