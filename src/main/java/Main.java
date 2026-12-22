public class Main {
    static void main() {
            Point p1 = new Point(1, 2);
            Point p2 = new Point(3, 4);

            System.out.println(p1.getX());
            System.out.println(p1.getY());

            System.out.println(p1.toString());
            
            System.out.println(p1.distance(p2));
            System.out.println(p1.distanceFromOrigin());

            p1.translate(10, 15);
            System.out.println(p1.getX());
            System.out.println(p1.getY());

            p1.setLocation(20, 10);

            System.out.println(p1.getX());
            System.out.println(p1.getY());

            Line line = new Line(p1, p2);
            System.out.println(line.toString());
            System.out.println(line.distance());
    }
}
