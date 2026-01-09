import java.util.Scanner;
public class vowelorNot
{
    public static String findIt(char ch)
	{
	   if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
	        return "Vowel";
	   else
	        return "Consonant";
	}
	public static void main(String args[])
	{
	   Scanner sc=new Scanner(System.in);
	   char ch;
	   
	   ch=sc.next().charAt(0);
	   String output=vowelorNot.findIt(ch);
	   
	   System.out.println("The given Character "+ch+" is: "+output);
	   
	   sc.close();
	}
}


