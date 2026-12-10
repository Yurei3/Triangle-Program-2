package Geometri;

public class RightAngledTriangle extends Triangle implements RightAngled {

    public RightAngledTriangle(Point leftCorner, double side1, double side2) {

        this.point1 = leftCorner;
        this.point2 = new Point(leftCorner.x, leftCorner.y + side2);
        this.point3 = new Point(leftCorner.x + side1, leftCorner.y);

        this.line1 = new Line(leftCorner, this.point2);
        this.line2 = new Line(this.point2, this.point3);
        this.line3 = new Line(this.point3, this.point1);
    }

    @Override
    public double getHypotenuse() {
        return line2.countDistanceBetweenPoints();
    }

    @Override
    public double[] getAngles() {

        double angle1 = 90;

        double angle2 = Math.toDegrees(
                Math.asin(line3.countDistanceBetweenPoints() /
                        line2.countDistanceBetweenPoints())
        );

        double angle3 = 180 - angle1 - angle2;

        return new double[]{angle1, angle2, angle3};
    }
}
