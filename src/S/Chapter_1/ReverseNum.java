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

class Reverse{
    //int num; 
    int rev=0;
    
   // public void setNum(int num){
        //this.num = num;
  
    //}
    
    public int getRev(int num){
        while(num != 0){
            int dig = num%10;
            rev = rev*10+dig;
            num = num/10;
            
            
        }
        return rev;
    }
    
}
public class ReverseNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Reverse r = new Reverse();
        System.out.print("Please enter the number: ");
        int num = sc.nextInt();
        //r.setNum(num);
        System.out.println("Reversed number is: "+r.getRev(num));
    }
    
}
