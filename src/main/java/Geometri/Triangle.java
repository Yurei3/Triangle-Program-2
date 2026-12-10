package Geometri;

public abstract class Triangle {
    protected Point point1;
    protected Point point2;
    protected Point point3;
    protected Line line1;
    protected Line line2;
    protected Line line3;

    public Triangle(Point point1, Point point2, Point point3) {
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;

        this.line1 = new Line(point1, point2);
        this.line2 = new Line(point2,point3);
        this.line3 = new Line(point3, point1);
}
    public Triangle(){
        this.point1 = new Point(0,0);
        this.point2 = new Point(1,1);
        this.point3 = new Point(2,0);


    }

    public double findCircumference(){
        double result = 0;
        result = line1.countDistanceBetweenPoints() + line2.countDistanceBetweenPoints() + line3.countDistanceBetweenPoints();
        return result;
}
    public double findArea(){
        double result = 0;
        double s = this.findCircumference()/2;
        result = Math.sqrt(s*(s-line1.countDistanceBetweenPoints())*(s-line2.countDistanceBetweenPoints())*(s-line3.countDistanceBetweenPoints()));
        return result;
    }

    public void changeCordsPoint1(Point newPoint){
        this.point1 = newPoint;
    }
    public void changeCordsPoint2(Point newPoint){
        this.point2 = newPoint;
    }
    public void changeCordsPoint3(Point newPoint){
        this.point3 = newPoint;
    }

    public String toString() {
        String tempString = "(" + this.point1.toString() + ")" + "," + "(" + this.point2.toString() + ")" +"," + "(" + this.point3.toString()+ ")";
        return tempString;
    }


    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public Point getPoint3() {
        return point3;
    }
}