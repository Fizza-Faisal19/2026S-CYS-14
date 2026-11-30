class Point {

    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distanceTo(Point p) {
        double dx = x - p.x;
        double dy = y - p.y;

        return Math.sqrt(dx * dx + dy * dy);
    }
}

public class Task24 {
    public static void main(String[] args) {

        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(0, 4);

        double a = p1.distanceTo(p2);
        double b = p2.distanceTo(p3);
        double c = p3.distanceTo(p1);

        double eps = 0.000001;

        if (Math.abs(a*a + c*c - b*b) < eps ||
                Math.abs(a*a + b*b - c*c) < eps ||
                Math.abs(b*b + c*c - a*a) < eps) {

            System.out.println("Right angled triangle");
        } else {
            System.out.println("Not a right angled triangle");
        }
    }
}