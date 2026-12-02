/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.overloading;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Bank1{
    public void calCulateIntrest(double amt){
        double si = amt * 4 / 100;
        System.out.println("Simple intrest on: "+amt+" intrest for saving account is: "+si);
    }
    
    public void calCulateIntrest(double amt, int year){
    double si = amt * 5 /100;
    System.out.println("Simple intrest on: "+amt+" for 5% percent intrest: "+si);
    double pyr = si * year;
    System.out.println("Simple intrest on: "+amt+"  for: " +year+ " is: "+pyr);
}
    
    public void calCulateIntrest(double amt, int year, double rate){
        double si = amt * rate / 100;
        System.out.println("Simple intrest on: "+amt+" for 5% percent intrest: "+si);
         double pyr = si * year;
         System.out.println("Simple intrest on: "+amt+"  for: " +year+ " is: "+pyr);
    }
}

public class Bank {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Bank1 b = new Bank1();
        System.out.print("Please enter amount: ");
        double amt = sc.nextDouble();
        System.out.print("Please enter year: ");
        int yr = sc.nextInt();
       b.calCulateIntrest(amt);
       b.calCulateIntrest(amt, yr);
       System.out.print("Please enter rate: ");
       double rate = sc.nextDouble();
       b.calCulateIntrest(amt, yr, rate);

   sc.close();
        
    }
}
