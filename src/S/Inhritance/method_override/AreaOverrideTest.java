/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance.method_override;

/**
 *
 * @author Dell
 */
class Shape {
    double width;
    double height;

    public Shape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        System.out.println("In parent class shape");
        return 0;
    }
}

class Rectangle extends Shape {
    public Rectangle(double w, double h) {
        super(w, h);
    }

    @Override
    public double area() {
        double area = width * height;
        return area;
    }
}

class Triangle extends Shape{

    public Triangle(double w, double h) {
        super(w, h);
    }

    @Override
    public double area() {
       double a = 0.5*width*height;
       return a;
    } 
}
public class AreaOverrideTest {
    public static void main(String[] args){
        Shape s = new Shape(2,4);
        Rectangle r = new Rectangle(23,5);
        Triangle t = new Triangle(6,8);
        
        Shape ref;
        ref = s;
        System.out.println("Shape area: " + ref.area());
        
        ref = r;
        System.out.println("Rectangle area: " + ref.area());
        
        ref = t;
        System.out.println("Triangle area: " + ref.area());
        
    }
}
