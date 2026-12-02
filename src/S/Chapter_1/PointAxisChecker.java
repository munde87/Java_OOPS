/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_1;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Point {
    double x;
    double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void checkAxisPosition() {
        if (x == 0 && y == 0) {
            System.out.println("The point (" + x + ", " + y + ") lies at the ORIGIN.");
        } else if (y == 0) {
            System.out.println("The point (" + x + ", " + y + ") lies on the X-AXIS.");
        } else if (x == 0) {
            System.out.println("The point (" + x + ", " + y + ") lies on the Y-AXIS.");
        } else {
            System.out.println("The point (" + x + ", " + y + ") lies in a quadrant (neither on the x-axis nor y-axis).");
        }
    }
}

public class PointAxisChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x-coordinate: ");
        double x = sc.nextDouble();
        System.out.print("Enter y-coordinate: ");
        double y = sc.nextDouble();

        Point p = new Point(x, y);
        p.checkAxisPosition();

      
    }
}
