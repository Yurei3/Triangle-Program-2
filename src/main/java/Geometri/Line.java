package Geometri;

public class Line {
    public Point startPoint;
    public Point endPoint;

    public Line(Point startPoint, Point endPoint){
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }
    public double countDistanceBetweenPoints(){
        double result = 0;

        result = Math.sqrt(Math.pow(this.endPoint.x - this.startPoint.x,2) + Math.pow(this.endPoint.y - this.startPoint.y,2));

        return  result;
    }
    public void makeLongerLine(Point startPoint, Point endPoint, double index){

        startPoint.x = startPoint.x * index;

        startPoint.y = startPoint.y * index;

        endPoint.x = endPoint.x * index;

        endPoint.y = endPoint.y * index;
    }
    public boolean isItPar(Point startPointL2, Point endPointL2){
        double kFactorOriginalLine = (this.endPoint.y - this.startPoint.y)/(this.endPoint.x - this.startPoint.x);
        double kFactorNewLine = (endPointL2.y - startPointL2.y)/(endPointL2.x - startPointL2.x);

        return (kFactorOriginalLine - kFactorNewLine) <= 0.0001;
    }
}
