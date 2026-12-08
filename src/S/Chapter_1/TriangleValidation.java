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

class Triangle2{
     double side1, side2, side3;

    public Triangle2(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    public void getValdiTriangle(){
        if ((side1 + side2 > side3) && (side1 + side3 > side2) && (side2 + side3 > side1))
        System.out.println("The triangle is valid");
        else
        System.out.println("The triangle is Invalid");
    }
    
    
}
public class TriangleValidation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first side of triangle: ");
        double s1 = sc.nextDouble();

        System.out.print("Enter the Second side of triangle: ");
        double s2 = sc.nextDouble();


        System.out.print("Enter the third side of triangle: ");
        double s3 = sc.nextDouble();
       
        Triangle2 t = new Triangle2(s1, s2, s3);
        t.getValdiTriangle();
        

    }
}
