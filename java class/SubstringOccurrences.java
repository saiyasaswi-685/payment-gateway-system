public class SubstringOccurrences {
    public static void main(String[] args) {
        String str = "hello hello world, hello everyone";
        String substring = "hello";
        
        int index = str.indexOf(substring);
        while (index != -1) {
            System.out.println("Found at index: " + index);
            index = str.indexOf(substring, index + 1); // Move to the next occurrence
        }
    }
}
