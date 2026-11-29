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

class Triangle1{
    double side1,side2,side3;
    
    Triangle1(double s1, double s2, double s3){
        side1 = s1;
        side2 = s2;
        side3 = s3;
        
    }
    
    public void getvalid(){
        double v = side1 + side2 + side3;
        if(v == 180){
            System.out.println("Triangle is valid Because it is 180");
        }
        else if(v > 180){
            System.out.println("Triangle is not valid because triangle is "+v+ " which is more than 180");
        }
        else{
            System.out.println("Triangle is not valid because triangle is "+v+ " which is more less 180");
        }
    }
}

public class Triangle {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Please enter the first side of triangle: ");
       double s1 = sc.nextInt();
       System.out.print("Please enter the second side of triangle: ");
       double s2 = sc.nextInt();
       System.out.print("Please enter the third side of triangle: ");
       double s3 = sc.nextInt();
       Triangle1 t = new Triangle1(s1,s2,s3);
       t.getvalid();
   }
}
