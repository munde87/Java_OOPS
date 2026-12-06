/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.dynamicRequirment;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Electricity{
    
    public double getDomesticBill(int u){
        double bill = u * 5;
        return bill;
    }
    
        public double getComercialBill(int u){
        double bill = u * 8;
        return bill;
    }
}

public class ElectricityBill {
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Electricity e = new Electricity();

        System.out.println("Select Connection Type:");
        System.out.println("1 for Domestic");
        System.out.println("2 for Commercial");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        
        System.out.print("Please enter your units: ");
        int u = sc.nextInt();      
        switch(choice){
            case 1:
             System.out.print("Domestic electricity bill is: " +e.getDomesticBill(u));
             break;
                    
            case 2: 
            System.out.print("Domestic electricity bill is: " +e.getComercialBill(u));
            break; 
            
            default:
            System.out.print("Inavlid choice");
        }
        }
  
}
