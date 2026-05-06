package exo4;

public class TestShape {
    public static void main(String[] args) {

       
        Rectangle r = new Rectangle(5, 3);
        Circle c = new Circle(2);

      
        System.out.println("Rectangle Area: " + r.area());
        System.out.println("Rectangle Perimeter: " + r.perimeter());

        System.out.println("Circle Area: " + c.area());
        System.out.println("Circle Perimeter: " + c.perimeter());
    }
}