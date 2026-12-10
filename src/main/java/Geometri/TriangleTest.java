package Geometri;

public class TriangleTest  {

    public static void main(String[] args) {
        //1
        Point testPoint1 = new Point(3,4);
        Point testPoint2 = new Point(-3,-4);

        //1 kod
        System.out.println(testPoint1.distansFromOrigo() == 5 && testPoint2.distansFromOrigo() == 5);
        System.out.println("Now points change it y coordinate + 3");
        testPoint1.moveVertical(3);
        System.out.println(testPoint1.y == 7);
        System.out.println("Now point2 change it y coordinate - 3");
        testPoint2.moveVertical(-3);
        System.out.println(testPoint2.y == -7);
        System.out.println("Now point1 change it x coordinate + 3");
        testPoint1.moveHorizontal(3);
        System.out.println(testPoint1.x == 6);
        System.out.println("Now point2 change it x coordinate - 3");
        testPoint2.moveHorizontal(-3);
        System.out.println(testPoint2.x == -6);
        System.out.println("================================= TIME FOR THE SECOND PART =========================================");

        //2
        Point line1Point1 = new Point(-1,-1);
        Point line1Point2 = new Point(2,2);
        Point line2And3Point1 = new Point(0,0);
        Point line2Point2 = new Point(3,3);
        Point line3Point2 = new Point(5,0);
        Line testLine1 = new Line(line1Point1, line1Point2);
        System.out.println("Counting distance between points and checking if its sqr of 18");
        System.out.println(testLine1.countDistanceBetweenPoints() == Math.sqrt(18));
        System.out.println("Making line *2 longer and checking if its equal to sqr of 72 ");
        testLine1.makeLongerLine(testLine1.startPoint, testLine1.endPoint, 2);
        System.out.println(testLine1.countDistanceBetweenPoints() == Math.sqrt(72));
        System.out.println("Checking if line 1 is parallel with line 2 (should be True)");
        System.out.println(testLine1.isItPar(line2And3Point1, line2Point2));
        System.out.println("Checking if line 1 is parallel with line 3 (should be False)");
        System.out.println(testLine1.isItPar(line2And3Point1, line3Point2));
        System.out.println("================================= TIME FOR THE THIRD PART =========================================");

        //3

        System.out.println("====================================testRightAngledTriangle=========================================");
        Point cornerRAT = new Point(1,1);
        RightAngledTriangle testRightAngledTriangle = new RightAngledTriangle(cornerRAT,3,4);

        System.out.println("Checking if triangle's circumference is equal to 12");
        System.out.println(testRightAngledTriangle.findCircumference() == 12);

        System.out.println("Checking if triangle's area is equal to 6");
        System.out.println(testRightAngledTriangle.findArea() == 6);

        System.out.println("Checking if triangle has points at (1,1), (4,1) and (1,5)");
        System.out.println(testRightAngledTriangle.toString());

        System.out.println("Checking if triangle has degrees at 90, 53 and 36 degrees");
        System.out.println(testRightAngledTriangle.getAngles()[0]);
        System.out.println(testRightAngledTriangle.getAngles()[1]);
        System.out.println(testRightAngledTriangle.getAngles()[2]);

        System.out.println("====================================testIsoscelesTriangle=========================================");

        Point corner = new Point(1,1);
        IsoscelesTriangle testIsoscelesTriangle =
                new IsoscelesTriangle(corner, 6, 4);

        System.out.println("Checking if circumference is equal to 16");
        System.out.println(testIsoscelesTriangle.findCircumference() == 16);

        System.out.println("Checking if area is equal to 12");
        System.out.println(testIsoscelesTriangle.findArea() == 12);

        System.out.println("Checking triangle points");
        System.out.println(testIsoscelesTriangle.toString());

        System.out.println("Checking base angle");
        System.out.println(testIsoscelesTriangle.countDegreesBasAngle());









    }
}