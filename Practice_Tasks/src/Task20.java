abstract class Shape {
    abstract double area();
}

class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Triangle extends Shape {

    double base;
    double height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Task20 {
    public static void main(String[] args) {

        Shape[] shapes = {
                new Circle(5),
                new Triangle(4, 6),
                new Circle(3)
        };

        double total = 0;

        for (int i = 0; i < shapes.length; i++) {
            System.out.println("Area: " + shapes[i].area());
            total += shapes[i].area();
        }

        System.out.println("Total Area: " + total);
    }
}