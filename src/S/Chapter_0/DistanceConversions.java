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

class Distance{
    double distance;
    public void getDistance(double d){
        distance = d;
    }
    
    public void convertAll() {
        double m = distance * 1000;
        double cm = distance * 100000;
        double inch = cm / 2.54;
        double feet = inch/12;

        System.out.println("Meters: " + m);
        System.out.println("Centimeters: " + cm);
        System.out.println("Inches: " + inch);
        System.out.println("Feet: " +feet);
    }
}

public class DistanceConversions {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the distance: "); 
       double d = sc.nextDouble();
       Distance ds = new Distance();
       ds.getDistance(d);
       ds.convertAll();
   }
}
