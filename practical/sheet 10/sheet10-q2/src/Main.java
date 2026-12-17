abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calculateArea();

    public void displayInfo() {
        System.out.println("Color: " + getColor());
        System.out.println("Area: " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }
    @Override
    public double calculateArea() {
        return width * height;
    }
}
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 2),
                new Rectangle("Blue", 4, 5)
        };
        for (Shape shape : shapes) {
            shape.displayInfo();
            System.out.println("----------------");
        }

    }
}