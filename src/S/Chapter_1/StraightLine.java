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
class Stright{
    double x1,y1,x2,y2,x3,y3;
    public void getStraightline(double x1,double y1, double x2, double y2, double x3, double y3){
        double a = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2);
        if(a == 0){
            System.out.println("All point fall on straigh line");
        }
        else{
            System.out.println("No all point not fall on straigh line");
        }
    }
}
public class StraightLine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Stright s = new Stright();
        System.out.println("Please emter all tha points: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        s.getStraightline(x1,y1,x2,y2,x3,y2);
      
    }
}
