import java.util.Scanner; 
 
public class VowelConsonantCounter { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
 
        // Get user input 
        System.out.print("Enter a string: "); 
        String input = scanner.nextLine(); 
 
        int vowelCount = 0; 
        int consonantCount = 0; 
 
        // Convert the input to lowercase to make the comparison case-insensitive 
        input = input.toLowerCase(); 
 
        // Loop through each character in the string 
        for (int i = 0; i < input.length(); i++) { 
            char ch = input.charAt(i); 
 
            // Check if the character is a vowel 
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') { 
                vowelCount++; 
            } 
            // Check if the character is a consonant (i.e., an alphabet letter that isn't a vowel) 
            else if (ch >= 'a' && ch <= 'z') { 
                consonantCount++; 
            } 
        } 
 
        // Display the results 
        System.out.println("Number of vowels: " + vowelCount); 
        System.out.println("Number of consonants: " + consonantCount); 
 
        scanner.close(); 
    } 
} 
 
 
