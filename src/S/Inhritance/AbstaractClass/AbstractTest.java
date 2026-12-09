/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance.AbstaractClass;

/**
 *
 * @author Dell
 */
abstract class Area{
    double width, height;
    
    Area(double width, double height){
        this.width = width;
        this.height = height;
        
    }
    public abstract double getArea(double width, double height);
    
    
    public abstract void showMe();
    
   public void show(){
       System.out.println("in show method");
   }
}

class Rectangle extends Area{

    public Rectangle(double width, double height) {
        super(width, height);
    }
    
   
    @Override
    public double getArea(double width, double height){
        double a = width * height;
        return a;
    }

    @Override
    public void showMe() {
       System.out.println("abstart method need to be override");
    }
    
    
    
       @Override
       public void show(){
       System.out.println("in rectangle method");
   }
}

class Triangle extends Area{
    
        public Triangle(double width, double height) {
        super(width, height);
    }
    
    @Override
    public double getArea(double width, double height){
        double a = 0.5*width * height;
        return a;
    }

    @Override
    public void showMe() {
         System.out.println("abstart method need to be override");
    }
    
    
    
       public void display(){
       System.out.println("in triangle method");
   }
}

public class AbstractTest {
    public static void main(String[] args){
       // Area area = new Area();
       /*Rectangle rect = new Rectangle();
       System.out.println("Area of rectangle is: "+rect.getArea(5, 10));
       rect.show();
       rect.showMe();
       Triangle t = new Triangle();
       System.out.println("Area of triangle is: "+t.getArea(5, 10));
       t.display();
       t.showMe();
       t.show();*/
       
       //second way by reference
       
       Area ref = new Rectangle(5,10);
       System.out.println("Area of rectangle is: "+ref.getArea(5, 10));
       ref.show();
       ref.showMe();
       Area ref2 = new Triangle(5,10);
       System.out.println("Area of triangle is: "+ref2.getArea(5, 10));
       ref2.showMe();
       //ref2.diaplay(); -- ye subclass ki own method ko diplay nhi karta hai 
       ref2.show();
       
       
    }
}
