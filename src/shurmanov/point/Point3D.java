package shurmanov.point;

public class Point3D {

    double x;
    double y;
    double z;

    public Point3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public String toString() {
        return "{" + x + " ; " + y + " ; " + z + "}";
    }

    public static void test() {
        Point3D p1  = new Point3D(1, 2, 3);
        Point3D p2 = new Point3D(-1, 0, 5);
        Point3D p3 = new Point3D(0, 0, 0);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

    }


}
