/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_0;

/**
 *
 * @author Dell
 */
import java.util.Scanner;
class Rectangle1{
    double length;
    double  breadth;
    double radius;
    public void setValues(double l, double b, double r)
    {
        length = l;
        breadth = b;
        radius = r;
    }
    public double getAreaofRet()
    {
        double a = length * breadth;
        return a;
    }
    public double getPrimeter()
    {
        double p = 2 * (length+breadth);
        return p;
    }
    
        public double getAreaofCircle()
    {
        double ar = 3.14*radius*radius;
        return ar;
    }
    public double getCircumference()
    {
        double c = 2*3.14*radius;
        return c;
    }
}
public class Rectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the length of rectangle: ");
        double l = sc.nextDouble();
        System.out.println("Please enter the breadth of rectangle: ");
        double b = sc.nextDouble();
        System.out.println("Please enter the radius of circle: ");
        double r = sc.nextDouble();
        Rectangle1 ob = new Rectangle1();
        ob.setValues(l, b, r);
        double a = ob.getAreaofRet();
        System.out.println("Area of rectangle is: " +a);
        
        double p = ob.getPrimeter();
        System.out.println("Perimeter of rectangle is: " +p);
        
        double ar = ob.getAreaofCircle();
        System.out.println("Area of circle is: " +ar);
        
        double c = ob.getCircumference();
        System.out.println("Circumference of circle is: " +c);
    
    
    
    }
    
}
