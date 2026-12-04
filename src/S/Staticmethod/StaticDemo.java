/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Staticmethod;

/**
 *
 * @author Dell
 */


public class StaticDemo {
     static int a = 3;
     static int b;
    
    public static void meth(int x){
        System.out.println("X: " +x);
        System.out.println("A: " +a);
        System.out.println("B: " +b);
        
    }
    
    static {
   System.out.println("Static block initialized.");
   b = a * 4;
    }
   public static void main(String args[]) {
     meth(42);
}
}
