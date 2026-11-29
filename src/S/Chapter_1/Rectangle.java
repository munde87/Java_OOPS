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

class Rectangle1{
    double l,b;
    
    public void getRectangle(double l, double b){
        double a = l * b;
        System.out.println("Area of rectangle is: "+a);
        double pr = 2 * (l + b);
        System.out.println("Perimeter of rectangle is: "+pr);
        if(a>pr){
            System.out.println("Area of recatangle is greater than perimeter of ractangle");
        }
        else if(a<pr){
            System.out.println("Perimeter of recatangle is greater than area of ractangle");
        }
        else{
            System.out.println("Area of recatangle and perimeter of ractangle are equal");
        }
    }
}
public class Rectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Rectangle1 r = new Rectangle1();
        System.out.print("Please enter the lenght of rectangle: ");
        double l = sc.nextDouble();
        System.out.print("Please enter the breadth of rectangle: ");
        double b = sc.nextDouble();
        r.getRectangle(l,b);
    }
}
