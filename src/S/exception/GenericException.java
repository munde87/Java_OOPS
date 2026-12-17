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
public class GenericException {
        public static void main(String[] args){
        try{
            String str = null;
            System.out.println("Length: "+str.length());
        }
        catch(Exception ex2){
            System.out.println("Ex: "+ex2);
        }
        }
}
