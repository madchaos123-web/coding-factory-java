package gr.aueb.cf.ch14;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point();
        Point p2 = new Point2D(1,1);
        Point p3 = new Point3D(1,1,1);

        p1.movePlus10();
        p2.movePlus10();
        p3.movePlus10();

        doPrint(p1);
        doPrint(p2);
        doPrint(p3);
    }

    public static void doMovePlusOne(Point p) {
        p.movePlusOne();
    }
    public static void doPrint(Point p) {
        System.out.println(p);
    }

}
