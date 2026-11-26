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

class Salary1{
    double basicSalary;
    
    public void getSalary(double bs){
        basicSalary = bs;
    }
    public double getgrosssalary(){
        
    double da = (basicSalary*40)/100;
    double hr = (basicSalary*20)/100;

    double gs = basicSalary+da+hr;
    
    return gs;
    
   

    }
}
public class Salary {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your basic salary: ");
        double bs = sc.nextDouble();
    Salary1 s = new Salary1();
    s.getSalary(bs);
    double gs = s.getgrosssalary();
    System.out.print("Gross salary is: "+gs);
    }
   
    
}
