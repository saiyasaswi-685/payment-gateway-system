public class mutieExpection {
    public static void main(String[] args) {
        int x,y,z;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            z=x/y;
            System.out.println("Division= "+z);
        }
        catch(ArithmeticException ae){
            System.out.println("Second paramenter should be non zero");
        }
        catch(NumberFormatException noe){
            System.out.println("Input should be numbers only");
        }
        catch(ArrayIndexOutOfBoundsException aiobe){
            System.out.println("problem requries minimum of two integers");
        }
        catch(Exception e)
        {
            System.out.println("Default Exception");
        }
        System.out.println("Task completed");

    }
}