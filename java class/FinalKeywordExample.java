public class FinalKeywordExample {
    public static void main(String[] args) {
        final int constantNumber = 10;

        
        final MyClass myObject = new MyClass();
        myObject.display();
    }
}

class MyClass {
    public void display() {
        System.out.println("This is a final object");
    }
}
