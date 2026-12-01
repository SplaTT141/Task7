public class Main {
    static void main() {
        Point p1 = new Point(5, 3);

        System.out.println(p1.getX());
        System.out.println(p1.getY());

        System.out.println(p1.distanceFromOrigin());

        p1.translate(2, 1);
        System.out.println(p1);

        Point p2 = new Point(10, 8);

        System.out.println(p1.distance(p2));

        p1.setLocation(1, 2);
        System.out.println(p1);

        Line line = new Line(p1, p2);

        System.out.println(line);
        System.out.println(line.length());
    }
}
