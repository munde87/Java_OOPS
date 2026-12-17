/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.exception;

/**
 *
 * @author Dell
 */
public class ExceptionDemoCaught {
         public static void main(String[] args){
      try{
        int a = 50, b = 20;
        
        int c = a/(b-b);
        
        System.out.println("C: "+c);
      } catch(ArithmeticException ex){
          System.out.println("Ex: "+ex);
      }
    }   
}
