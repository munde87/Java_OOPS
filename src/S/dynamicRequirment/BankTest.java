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

class Bank{
    String aname, atype;
    long ano; 
    double balance;
    
  Bank(String aname, long ano, String atype, double balance){
      this.aname = aname;
      this.ano = ano;
      this.atype = atype;
      this.balance = balance;
      
  }
  public void daposite(double amt){
      balance = balance + amt;
      System.out.print("Rs:"+amt+ " Credited to Account balance is: Rs:"+balance);
  }
    public void withdraw(double amt){
        if(amt <= balance){
      balance = balance - amt;
      System.out.print("withdarw Amount is Rs:"+amt+ " Balanace  in Account balance is: Rs:"+balance);
        }
      else{
              System.out.print("Insufficent balance");
              
  }
}
    
    public void checkbalance(){
        System.out.print("Balance is: " +balance);
    }
    
    public void adetails(){
        System.out.println("Account holder name is: "+aname);
        System.out.println("Account  no is: "+ano);
        System.out.println("Account holder balance is: "+balance);
       
    }
}


public class BankTest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Bank[] bank = new Bank[5];
        bank[0] = new Bank("Ash dhole" , 860015980386000L, "saving", 99999999);
        bank[1] = new Bank("Piyush nipane" , 755928060575592L, "saving", 99999999);
        bank[2] = new Bank("Sahil ramteke" , 860015980386001L, "saving", 99999999);
        bank[3] = new Bank("Shubham munde" , 87671521228767L, "saving", 999999999);
        bank[4] = new Bank("Tushar kherde" , 860015980386011L, "current", 0.11);
        
        while(true){
            System.out.println("!!!Welcome to Forven Group Bank ");
            System.out.print("Please Enter your Account no: ");
            long ano = sc.nextLong();
            boolean isFound = false;
            for(int i = 1; i<bank.length; i++){
                if(ano == bank[i].ano){
                    isFound = true;
                    System.out.print("Please Enter account type: ");
                    String atype = sc.next();
                    if(atype.equals(bank[i].atype)){
                        System.out.println("press 1 for Deposite\n press 2 for withdraw\n press 3 for check balance\n press 4 for Account Details");
                        int op = sc.nextInt();
                        if(op == 1){
                            System.out.print("Please Enter your Amount: ");
                            double amt = sc.nextDouble();
                            bank[i].daposite(amt);
                        }
                        else if(op == 2){
                            System.out.print("Please Enter your Amount: ");
                            double amt = sc.nextDouble();
                            bank[i].withdraw(amt);
                        }
                        else if(op == 3){
                            bank[i].checkbalance();
                        }
                        
                        else if(op == 4){
                            bank[i].adetails();
                        }
                        
                        else{
                            System.out.print("Please enter the correct choice");
                        }
                        
                    }
                    else {
                        System.out.println("Please Check your accounr type and try again");
                    }
                }
            }
            if(isFound == false){
                System.out.print("Please Enter the correct Account no");
            }
        }
    }
}

