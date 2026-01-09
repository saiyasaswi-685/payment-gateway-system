public class stringOpeartion {
    public static void main(String[] args) {
        String s1 = "Life is beautiful";
        System.out.println("given string s1 = "+s1);
        System.out.println("Length ="+s1.length());
        System.out.println("character at  1 index  is : "+s1.charAt(1));
        System.out.println("index of character 'i' : "+s1.indexOf('i'));
        System.out.println("index of string 'is' at  : "+s1.indexOf("is"));
        System.out.println("index of character 'i'  from last : "+s1.lastIndexOf('i'));
        System.out.println("check for 'is' avalible in the string: "+s1.contains("is"));
        System.out.println("Lower case string : "+s1.toLowerCase());
        System.out.println("Upper case string : "+s1.toUpperCase());
        System.out.println("After applying trim : "+s1.trim()); // only before the string and after the string only the white space is removed.
        System.out.println("Substring from index   4: "+s1.substring(4));// white spaces  also consider as as character
        System.out.println("Substring from index   4 to 7 : "+s1.substring( 4,7));
        System.out.println("replace 'Life' with  'sai yasaswi' : "+s1.replace("Life","sai yasaswi"));
        String Words[] = s1.split(" "); // words[] = {"Life","is","beautiful"}
        System.out.println(Words[0]);
        System.out.println(Words[1]);
        System.out.println(Words[2]);
        for(int i=0;i<Words.length;i++) 
        {
            System.out.println(Words[i]); // lengthOf is applicable for string and length is applicable for loop
        } 
        
        String s2 = "ram";
        String s3 = "hanuma";
        String s4 = "sita";
        System.out.println(s3.compareTo(s4));
        System.out.println(s2.compareTo(s3));

  
    }
}
