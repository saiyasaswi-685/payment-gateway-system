public class sai {
    
}
public class ExceptionDemo12 
{
    class TooYoungException extends RuntimeException
    {
        public TooYoungException
        {
            super();
        }
        public TooYoungexception(String msg)
        {
            super(msg);
        }
    }
    class TooOldException extends RuntimeException
    {
        public TooOldException(String msg)
        {
            super(msg);
        }
    } 
    import java.util.InputMismatchException;
import java.util.Scanner;
    class MarraigeEligibility
    {
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            int age;
            try
            {
                age = sc.nextInt();
                if(age < 18)
                {
                    throw new TooYoungException("You are not eigible for marraige. Wait for some more time");
                }
                    else if(age > 45)
                       throw new TooYoungException("Sorry!");
                    else
                    {
                        System.out.println("You are eligible for marraige");
                    }
                catch(InputMismatchException ime)
                {
                    System.out.println("Input should be in only ");
                }
                
            }
        }
    }
}