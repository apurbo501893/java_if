interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }
}

class Circle implements Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return 3.1416 * radius * radius;
    }
}

class Triangle implements Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape r1 = new Rectangle(5, 3);
        Shape c1 = new Circle(4);
        Shape t1 = new Triangle(6, 8);

        System.out.printf("Rectangle Area: %.2f%n", r1.getArea());
        System.out.printf("Circle Area: %.2f%n", c1.getArea());
        System.out.printf("Triangle Area: %.2f%n", t1.getArea());
    }
}