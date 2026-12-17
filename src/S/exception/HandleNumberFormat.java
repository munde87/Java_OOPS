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
public class HandleNumberFormat {
    public static void main(String[] args){
        try
        {
            String str = "1234A";
            Integer.parseInt(str);
        } catch(NullPointerException ex){
            System.out.println("Ex: "+ex);
        }
    }
}
