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

class ProfitorLoss1{
    double CostPrice;
    double SellingPrice;
    
    public void SetPrices(double cp, double sp){
        CostPrice = cp;
        SellingPrice = sp;
    }
    public void getProfitorLoss(){
        if(SellingPrice > CostPrice){
            System.out.print("The seller has made Profit of "+ (SellingPrice - CostPrice) + " Rs");
        }
        else if(SellingPrice < CostPrice){
            System.out.print("The seller has loss of "+ (CostPrice - SellingPrice) + " Rs");
        }
        else{
            System.out.print("The seller has nop profit no loss");
        }
    }
}


public class ProfitOrLoss {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Plese enter the cost price: ");
        double cp = sc.nextDouble();
        System.out.print("Plese enter the selling price: ");
        double sp = sc.nextDouble();
        
        ProfitorLoss1 pl = new ProfitorLoss1();
        pl.SetPrices(cp, sp);
        pl.getProfitorLoss();
    }       
}
