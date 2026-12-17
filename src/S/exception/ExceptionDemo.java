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
public class ExceptionDemo {
        public static void main(String[] args){
        int a = 50, b = 20;
        
        int c = a/(b-b);
        
        System.out.println("C: "+c);
    }
}
