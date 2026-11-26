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
class Circle1{
    double radius;
    public void setRad(double r)
    {
        radius = r;
    }
    public double getArea()
    {
        double a = 3.14*radius*radius;
        return a;
    }
    public double getCircumference()
    {
        double c = 2*3.14*radius;
        return c;
    }
}
public class Circle {
    public static void main(String[] args)
    {
        Circle1 ob = new Circle1();
        ob.setRad(4.0);
        double a = ob.getArea();
        System.out.println("Area of circle is: "+a);
        double c = ob.getCircumference();
             System.out.println("Circumference of circle is: "+c);
    }
    
}
