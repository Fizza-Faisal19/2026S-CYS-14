class Rectangle {
    double width;
    double height;

    Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }

    boolean isSquare() {
        return width == height;
    }
}

public class Task4 {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(5, 4);
        Rectangle r2 = new Rectangle(6, 6);

        System.out.println("Area 1: " + r1.area());
        System.out.println("Perimeter 1: " + r1.perimeter());

        System.out.println("Area 2: " + r2.area());
        System.out.println("Perimeter 2: " + r2.perimeter());

        System.out.println("Rectangle 1 is square: " + r1.isSquare());
        System.out.println("Rectangle 2 is square: " + r2.isSquare());

        if (r1.area() > r2.area()) {
            System.out.println("Rectangle 1 has larger area");
        } else if (r2.area() > r1.area()) {
            System.out.println("Rectangle 2 has larger area");
        } else {
            System.out.println("Both have equal areas");
        }
    }
}
