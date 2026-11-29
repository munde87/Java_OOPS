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

class AbsoluteValue{
    double num;
    
    public void setNum(double n){
        num = n;
    }
    
    public double getNum(){
        double abnum = Math.abs(num);
        return abnum;
    }
}
public class Absolute {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Plese enter the number: ");
        double n = sc.nextDouble();
        AbsoluteValue abs = new AbsoluteValue();
        abs.setNum(n);
        System.out.println("The absolute value of: "+n+ " is: "+abs.getNum());
    }
}
