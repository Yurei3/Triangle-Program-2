package Geometri;

public class IsoscelesTriangle extends Triangle{

    public IsoscelesTriangle(Point leftCorner,double sideBas, double sideHeight){
        double halfSide = sideBas/2;

        this.point1 = leftCorner;
        this.point2 = new Point(leftCorner.x + halfSide, leftCorner.y + sideHeight );
        this.point3 = new Point(leftCorner.x + sideBas, leftCorner.y);

        this.line1 = new Line(leftCorner,this.point2);
        this.line2 = new Line(this.point2, this.point3);
        this.line3 = new Line(this.point3, this.point1);
    }

    public double countDegreesBasAngle(){
        double halfSide = this.line3.countDistanceBetweenPoints()/2;
        double basAngle = Math.toDegrees(Math.asin(halfSide/this.line2.countDistanceBetweenPoints()));

        return basAngle;
    }
    @Override
    public String toString() {
        String tempString = super.toString() + "with base angle at" + this.countDegreesBasAngle() + "degrees";
        return tempString;
    }
}
