public class ExceptionHandlingExample {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        try {
            // This line will throw an ArrayIndexOutOfBoundsException
            System.out.println("Accessing element at index 3: " + numbers[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Catching and handling the exception
            System.out.println("Exception caught: " + e);
            System.out.println("Array index is out of bounds. Please check the index.");
        } finally {
            // This block always executes, regardless of whether an exception occurred or not
            System.out.println("Execution completed.");
        }
    }
}