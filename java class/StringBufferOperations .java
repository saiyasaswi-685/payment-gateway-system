 
 

public class StringBufferOperations  
{ 
    public static void main(String[] args)  
     { 
        // Creating a StringBuffer with initial content 
        StringBuffer sb = new StringBuffer("Hello, World!"); 
 
        // Removing a single character at a specific index 
        int indexToRemove = 5; 
        System.out.println("Original StringBuffer: " + sb); 
        sb.deleteCharAt(indexToRemove); 
        System.out.println("After removing character at index " + indexToRemove + ": " + sb); 
 
        // Deleting a substring using start and end indexes 
        int start = 6; 
        int end = 11; 
        sb.delete(start, end); 
        System.out.println("After deleting from index " + start + " to " + end + ": " + sb); 
    } 
}