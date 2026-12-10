package Geometri;

public class EquilateralTriangle extends Triangle{

    public EquilateralTriangle(Point cornerLeft, double side1){
        double a = side1/2;
        this.point1 = cornerLeft;
        this.point2 = new Point(getPoint1().x+ a,Math.sqrt(Math.pow(side1,2)-Math.pow(a,2)));
        this.point3 = new Point(getPoint1().x + side1, getPoint1().y);
    }
}
