import java.util.*;

abstract class Shape {
    abstract double area();

    public static void main(String[] args) {

        List<Shape> list = Arrays.asList(
            new Rectangle(5, 4),
            new Rectangle(6, 3)
        );

        for (Shape s : list) {
            System.out.println("Area: " + s.area());
        }
    }
}