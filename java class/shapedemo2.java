abstract class Shape{
    String color;
    double area;
    public Shape(String color){
        this.color = color;
    }
    public abstract void calculateArea();
    public void showArea(){
        System.out.println("Area = "+area);
    }
    public void showColor(){
        System.out.println("Color of shape is:"+color);
    }

}
class Rectangle extends Shape{
double L,B;
public Rectangle(String color, double L, double B){
    super(color);
    this.L = L;
    this.B = B; 
}
@Override
public void calculateArea(){
    area = L*B;
}
}
class Circle extends Shape{
    double radius;
    public Circle(String color, double radius){
        super(color);
        this.radius = radius;
    }
    @Override
    public void calculateArea(){
        area = 3.142* radius*radius;
    } 
}
public class Shapedemo2 {
    public static void displayArea(Shape s){
        if(s instanceof Rectangle){
            System.out.println("S hold the rectangle instance now");
        }
        else if(s instanceof Circle){
            System.out.println("S holds the circle instance now");
        }
        s.calculateArea();
        s.showColor();
        s.showArea();
    }
    public static void main(String[] args) {
        displayArea(new Rectangle("RED", 25, 24));
        displayArea(new Circle("BLUE",5));
    }
}