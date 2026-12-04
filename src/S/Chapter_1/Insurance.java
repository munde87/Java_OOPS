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

class Customer{
    String health,gender,loc;
    int age;
    
    Customer(String h, int age, String gender, String loc){
        health = h;
        this.age = age;
        this.gender = gender;
        this.loc = loc;
        
    }
 public void getPremium(Scanner sc){
if((health.equalsIgnoreCase("excellent")) && (age >= 25 && age <= 35) && (loc.equalsIgnoreCase("city")) && (gender.equalsIgnoreCase("male")))
{
System.out.print("Dear customer congrulation, You are eligiable for insurance policy, Please enter the policy amount upto 2 lakh only: ");
double amt = sc.nextDouble();

if(amt <= 200000)
{
double pre = (amt*4)/1000;
System.out.println("Dear customer your premium is rs: " + pre + " for policy amount rs: " + amt);
}
else 
{
System.out.print("Please check the policy amount its exceeds beyond value of 2 lakh");
}
}

else if((health.equalsIgnoreCase("excellent")) && (age >= 25 && age <= 35) && (loc.equalsIgnoreCase("city")) && (gender.equalsIgnoreCase("female")))
{
System.out.print("Dear customer congrulation, You are eligiable for insurance policy, Please enter the policy amount upto 1 lakh only: ");
double amt = sc.nextDouble();

if(amt <= 100000)
{
double pre = (amt*3)/1000;
System.out.println("Dear customer your premium is rs: " + pre + " for policy amount rs: " + amt);
}
else 
{
System.out.print("Please check the policy amount its exceeds beyond value of 1 lakh");
}
}

else if((health.equalsIgnoreCase("poor")) && (age >= 25 && age <= 35) && (loc.equalsIgnoreCase("poor")) && (gender.equalsIgnoreCase("male")))
{
System.out.print("Dear customer congrulation, You are eligiable for insurance policy, Please enter the policy amount upto 10,000 only: ");
double amt = sc.nextDouble();

if(amt <= 10000)
{
double pre = (amt*6)/1000;
System.out.println("Dear customer your premium is rs: " + pre + " for policy amount rs: " + amt);
}
else 
{
System.out.print("Please check the policy amount its exceeds beyond value of 10,000");
}
}

else {
System.out.println("You are not eligible for insurance");
}

    }
    
}


public class Insurance {
    public static void main(String[] args){
        char ch = ' ';
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("!!!Hs group Insurance pvt.ltd!!!");
            System.out.print("Please enter customer health(Excellent/poor): ");
            String health = sc.next();
            System.out.print("Please enter the age of customer: ");
            int age = sc.nextInt();
            System.out.print("Please enter the location of customer (city/village): ");
            String loc = sc.next();
            System.out.print("Please enter the gender of customer (male /female): ");
            String gender = sc.next();
            
            
            Customer cu = new Customer(health,age,gender,loc);
            cu.getPremium(sc);
            
            
            System.out.print("DO you want to continue again(y/n): ");
            ch = sc.next().charAt(0);
        }
        while(ch == 'y' || ch == 'Y');
        System.out.print("Thank you!");
    } 
}









    