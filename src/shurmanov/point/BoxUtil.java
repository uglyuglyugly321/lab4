package shurmanov.point;

import shurmanov.box.Box;


public class BoxUtil {
    public static void putPoint(Box<Point3D> box) {
        if (box.isEmpty()) {
            double x = Math.random() * 10;
            double y = Math.random() * 10;
            double z = Math.random() * 10;

            Point3D point = new Point3D(x, y, z);
            box.put(point);
        }
        else {
            System.out.println("Коробка уже содержит объект: " + box);
        }

    }

    public static void test() {
        Box<Point3D> box = new Box<>();
        putPoint(box);
        System.out.println("Содержимое коробки после первого вызова: " + box);

        putPoint(box);
        System.out.println("Содержимое коробки после второго вызова: " + box);
    }
}
