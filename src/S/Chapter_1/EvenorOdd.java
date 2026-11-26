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

class EvenorOdd1{
    int num;
    
    public void setNum(int n){
        num = n;
    }
    
    public void getEvenorOdd(){
        if(num % 2 == 0)
            System.out.print("The number is even");
        else
            System.out.println("The number is odd");
    
    }
    
}
public class EvenorOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        EvenorOdd1 ob = new EvenorOdd1();
        ob.setNum(num);
        ob.getEvenorOdd();
    }
}
