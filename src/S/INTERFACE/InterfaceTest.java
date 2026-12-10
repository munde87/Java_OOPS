/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.INTERFACE;

/**
 *
 * @author Dell
 * 
 * 
 * 
 * 
 * 
 * 
 */

interface Area{
    public double getArea(double w, double h);
}

class Rectangle implements Area {
    
    @Override
     public double getArea(double w, double h){
         double A = w * h;
         return A;
     }
}

class Triangle implements Area {
    
    @Override
     public double getArea(double w, double h){
         double A = 0.5 * w * h;
         return A;
     }
}
public class InterfaceTest {
    public static void  main(String[] args){
        Area a = new Rectangle();
        System.out.println("Area of Rectangle is: " +a.getArea(6, 4));
         Area t = new Triangle();
        System.out.println("Area of Triangle is: " +t.getArea(6, 4));
    }
}



