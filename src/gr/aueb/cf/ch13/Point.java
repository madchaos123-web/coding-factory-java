package gr.aueb.cf.ch13;

public class Point {
    private double x;
    private double y;

    private Point() {
    }

    /**
     * Factory method to create a new Point instance.
     * @return a new Point object
     */
    public static Point getInstance(){
        return new Point();
    }

}
