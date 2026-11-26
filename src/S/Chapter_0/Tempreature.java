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

class Tempreature1{
    double feranite;
    
    public void getFeranite(double fr){
    feranite = fr;
}
    
    public double getTempreature(){
        double temp = (feranite - 32)*5/9;
        return temp;
    }
}

public class Tempreature {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the temperature in feranite: ");
        double fr = sc.nextDouble();
        Tempreature1 t = new Tempreature1();
        t.getFeranite(fr);
        System.out.print("The tempreature in degree is: " +t.getTempreature());
    }
    
}
