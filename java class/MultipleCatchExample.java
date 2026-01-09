public class MultipleCatchExample {

    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            int result = 10 / 0;  // This will throw an ArithmeticException
            System.out.println("Accessing element at index 3: " + numbers[3]);  // This will throw ArrayIndexOutOfBoundsException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: ArithmeticException - " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: ArrayIndexOutOfBoundsException - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception caught: General Exception - " + e.getMessage());
        }
        System.out.println("Program execution continues...");
    }
}