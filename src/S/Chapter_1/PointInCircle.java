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

class Circle {
    private double centerX;
    private double centerY;
    private double radius;

    public Circle(double centerX, double centerY, double radius) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }

    public void checkPointPosition(double px, double py) {
        double distance = Math.sqrt(Math.pow(px - centerX, 2) + Math.pow(py - centerY, 2));
        double epsilon = 1e-9;

        if (Math.abs(distance - radius) < epsilon) {
            System.out.println("The point (" + px + ", " + py + ") lies ON the circle.");
        } else if (distance < radius) {
            System.out.println("The point (" + px + ", " + py + ") lies INSIDE the circle.");
        } else {
            System.out.println("The point (" + px + ", " + py + ") lies OUTSIDE the circle.");
        }
    }
}

public class PointInCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter center x-coordinate: ");
        double cx = sc.nextDouble();
        System.out.print("Enter center y-coordinate: ");
        double cy = sc.nextDouble();
        System.out.print("Enter radius of the circle: ");
        double r = sc.nextDouble();

        Circle c = new Circle(cx, cy, r);

        System.out.print("Enter point x-coordinate: ");
        double px = sc.nextDouble();
        System.out.print("Enter point y-coordinate: ");
        double py = sc.nextDouble();

        c.checkPointPosition(px, py);

        
    }
}
