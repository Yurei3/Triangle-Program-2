package Geometri;

public class Point {
    public double x;
    public double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distansFromOrigo() {

        double result = 0;
        result = Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
        return result;
    }

    public void moveHorizontal(double stepsHorizontal) {
        this.x = this.x + stepsHorizontal;
    }

    public void moveVertical(double stepsVertical) {
        this.y = this.y + stepsVertical;
    }

    @Override
    public String toString(){
        String tempString = this.x + "," + this.y;
        return tempString;

    }
}
