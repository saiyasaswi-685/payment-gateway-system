import java.util.Scanner;
public class string1 {
     public static void main(String[] args) {
        String s1 ="ACET";
        String s2  = new String("ACET");
        String s3 ="acet";
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s3));

     }
}
// methods of string class;
// 1) length() = it is used to find the number of characters in the sttring
// 2) (()equals() = it is used to compare two strings
// 3) equalsIgnoreCase() = it is used to compare two strings by ignoring them
// 4) concat() = it is used to concatenete two strings
