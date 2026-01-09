public class StringBufferExample {
    public static void main(String[] args) {
        StringBuffer strBuffer = new StringBuffer("Hello World");

        System.out.println("Original: " + strBuffer);
        
        // Delete character at index 5
        strBuffer.deleteCharAt(5);
        System.out.println("After deleting character: " + strBuffer);

        // Remove first 5 characters
        strBuffer.delete(0, 5);
        System.out.println("After removing first 5 characters: " + strBuffer);

        // Clear all characters
        strBuffer.setLength(0);
        System.out.println("After removing all characters: " + strBuffer);
    }
}

