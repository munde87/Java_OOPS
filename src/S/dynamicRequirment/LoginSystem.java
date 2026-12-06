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

class Login{
    String name, password;
    
    Login(String name, String password){
        this.name = name;
        this.password = password;
    }
    
    
}

public class LoginSystem {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        char ch = ' ';
        
        Login[] login = new Login[5];
        login[0] = new Login("Shubham", "Shubham8767");
        login[1] = new Login("Shubh", "Shubh8767");
        login[2] = new Login("Smash", "Smashm8767");
        login[3] = new Login("Ash", "Ash8767");
        login[4] = new Login("Piyush", "Piyush@8767");
        
        do{
            System.out.println("!!!WELCOME BACK USER!!!");
            System.out.print("Please enter your Registered name: ");
            String name = sc.nextLine();
            System.out.print("Please enter your resgistered password: ");
            String password = sc.nextLine();
          
            boolean isLogin = false;
            
            for(int i = 0; i < login.length; i++){
                if(name.equals(login[i].name) && password.equals(login[1].password)){
                    isLogin = true;
                    System.out.print("Congrukation Your login Sucessfully");
                }
            }
            if(!isLogin){
                System.out.println("Login failed, Try again");
            }
            System.out.print("DO you want to Login again(y/n): ");
            ch = sc.next().charAt(0);
            sc.nextLine();
        }
     while(ch == 'y' || ch == 'Y');
     System.out.print("Thank you!");
    }

}
