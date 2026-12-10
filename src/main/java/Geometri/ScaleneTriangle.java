package Geometri;

public class ScaleneTriangle extends Triangle {

    public ScaleneTriangle(Point leftCorner, Point middlePoint, Point rightPoint) {
        this.point1 = leftCorner;
        this.point2 = middlePoint;
        this.point3 = rightPoint;
        this.line1 = new Line(leftCorner,middlePoint);
        this.line2 = new Line(middlePoint, rightPoint);
        this.line3 = new Line(rightPoint, leftCorner);

        if (this.line1.countDistanceBetweenPoints() == this.line2.countDistanceBetweenPoints()) {
           this.line1.makeLongerLine(line1.startPoint, line1.endPoint, 2);
        }
        if (this.line2.countDistanceBetweenPoints() == this.line3.countDistanceBetweenPoints()) {
            this.line2.makeLongerLine(line1.startPoint, line1.endPoint, 1.5);
        }
        if (this.line1.countDistanceBetweenPoints() == this.line3.countDistanceBetweenPoints()) {
            this.line2.makeLongerLine(line1.startPoint, line1.endPoint, 1.75);
        }
    }
}
