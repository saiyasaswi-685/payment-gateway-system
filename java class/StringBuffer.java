public class StringBuffer{
    public static void main(String[] args) {
        // Create a StringBuffer object
        StringBuffer strBuffer = new StringBuffer("Hello World!");

        // Display original string
        System.out.println("Original String: " + strBuffer);

        // Delete the character at index 5 (removes the space in "Hello World")
        strBuffer.deleteCharAt(5);
        System.out.println("After deleting character at index 5: " + strBuffer);

        // Remove a range of characters (from index 5 to 7, removes "Wo")
        strBuffer.delete(5, 7);
        System.out.println("After removing characters from index 5 to 7: " + strBuffer);
    }
}