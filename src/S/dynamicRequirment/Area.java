/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.dynamicRequirment;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Area1{
    public double getCircleArea(double r){
        double A = Math.PI*r;
        return A;
    }
    public double getRecttArea(double w, double h){
        double A = w*h;
        return A;
    }
    public double getTriangleArea(double a, double b, double c){
        double s = (a+b+c)/2;
        double A = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        return A;
    }
}

 
public class Area {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Area1 area = new Area1();
    System.out.print("Please enter the radius: ");
    int r = sc.nextInt();
    System.out.println("Area of circle: " +area.getCircleArea(r));
    System.out.print("Please enter the height: ");
    int h = sc.nextInt();
    System.out.print("Please enter the weight: ");
    int w = sc.nextInt();
    System.out.println("Area of circle: " +area.getRecttArea(h,w));
    System.out.print("Please enter the side of triangle: ");
    int a = sc.nextInt();
    System.out.print("Please enter the side of triangle: ");
    int b = sc.nextInt();
    System.out.print("Please enter the side of triangle: ");
    int c = sc.nextInt();
    System.out.println("Area of circle: " +area.getTriangleArea(a, b, c));
    
    }
    
    
}
